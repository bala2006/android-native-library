import {readdirSync,readFileSync,statSync,realpathSync} from 'node:fs';
import {resolve,join,relative,extname} from 'node:path';
import {createHash} from 'node:crypto';
import {pathToFileURL} from 'node:url';
const excluded=new Set(['.git','.gradle','.idea','.kotlin','build','node_modules','generated','distributions','.anl','vendor','third_party']);
const extensions=new Set(['.kt','.java','.cpp','.cc','.c','.h','.hpp','.xml']);
const uiExtensions=new Set(['.kt','.java']);
const isTokenFile=p=>/(^|\/)(theme|designsystem|design-system|tokens|res\/values[^/]*)\//i.test(p)||/(?:Theme|Tokens|Palette|Colors|Dimensions|Spacing|Typography|Shapes)\.kt$/.test(p);
// Lexical leads only, not an AST or whole-program reachability analyzer.
export function audit(root,{maxFiles=15000,maxBytes=512000,maxTotalBytes=32*1024*1024}={}){
 const abs=realpathSync(root),findings=[],hashes=new Map(),skipped=[];let scanned=0,bytes=0,limited=false;
 const report=(kind,path,line,detail)=>findings.push({kind,path,line,detail,confidence:'candidate',action:'review'});
 function walk(dir){
  for(const e of readdirSync(dir,{withFileTypes:true}).sort((a,b)=>a.name.localeCompare(b.name))){
   if(excluded.has(e.name)||e.isSymbolicLink())continue;
   const full=join(dir,e.name),p=relative(abs,full).replaceAll('\\','/');
   if(e.isDirectory()){walk(full);if(limited)return;continue}
   if(!e.isFile()||!extensions.has(extname(p)))continue;
   if(scanned>=maxFiles){limited=true;return}
   const size=statSync(full).size;if(size>maxBytes){skipped.push({path:p,reason:'file size cap'});continue}
   if(bytes+size>maxTotalBytes){limited=true;return}
   const source=readFileSync(full,'utf8');scanned++;bytes+=size;
   if(size>=200){const hash=createHash('sha256').update(source.replaceAll('\r\n','\n')).digest('hex');const group=hashes.get(hash)||[];group.push(p);hashes.set(hash,group)}
   if(!uiExtensions.has(extname(p)))continue;
   const rows=source.split(/\r?\n/);const isUi=/@Composable\b|androidx\.compose\.|android\.view\./.test(source);
   for(let i=0;i<rows.length;i++){
    const row=rows[i];if(/^\s*(\/\/|\/\*|\*)/.test(row))continue;
    if(isUi&&!isTokenFile(p)){
     for(const m of row.matchAll(/\bColor\(0x[0-9a-fA-F]{6,8}\)/g))report('raw-color',p,i+1,m[0]);
     for(const m of row.matchAll(/\b(\d+(?:\.\d+)?)\.dp\b/g)){
      const n=Number(m[1]);if(n===0||n===1||n===2)continue;
      report(Number.isInteger(n)&&(n%4===0||n%6===0||n%8===0)?'inline-dimension':'off-grid-dimension',p,i+1,m[0]);
     }
    }
    for(const m of row.matchAll(/\bprivate\s+(?:fun|val|var|class|object)\s+([A-Za-z_]\w*)\b/g)){
     const name=m[1],count=(source.match(new RegExp('\\b'+name+'\\b','g'))||[]).length;
     if(count===1)report('private-symbol-no-text-reference',p,i+1,name+'; inspect annotations, external entry points and compiler/IDE evidence');
    }
   }
  }
 }
 walk(abs);for(const group of hashes.values())if(group.length>1)findings.push({kind:'exact-file-clone',paths:group,confidence:'candidate',action:'review',detail:'Identical text after newline normalization; may be intentional across variants'});
 return {scanned,bytes,limited,skipped,findings,limitations:['Read-only lexical hints; strings/comments may trigger findings.','No AST, variant resolution, reflection/JNI or dynamic resource analysis.','Exact whole-file clones only; semantic duplication requires review.','No automatic deletion; check language-aware tools and runtime entry points.']};
}
if(process.argv[1]&&import.meta.url===pathToFileURL(process.argv[1]).href){const target=process.argv[2];if(!target)throw Error('Usage: node audit-codebase.mjs PROJECT_ROOT');console.log(JSON.stringify(audit(resolve(target)),null,2));}
