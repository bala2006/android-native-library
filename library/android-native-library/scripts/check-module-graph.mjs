import {readFileSync} from 'node:fs';
import {pathToFileURL} from 'node:url';
const allowedKinds=new Set(['app','feature','core','api']);
export function checkGraph(input){
 const errors=[],byId=new Map();
 if(!Array.isArray(input?.modules))return ['Expected modules array'];
 for(const m of input.modules){
  if(!m||typeof m.id!=='string'||!m.id||!allowedKinds.has(m.kind)||!Array.isArray(m.dependsOn)||m.dependsOn.some(d=>typeof d!=='string')){errors.push('Invalid module entry');continue}
  if(byId.has(m.id)){errors.push('Duplicate module: '+m.id);continue}byId.set(m.id,m);
 }
 for(const m of byId.values())for(const d of m.dependsOn){
  const target=byId.get(d);if(!target){errors.push(m.id+' -> unknown '+d);continue}
  if(m.id===d)errors.push(m.id+' self dependency');
  if(m.kind!=='app'&&target.kind==='app')errors.push(m.id+' must not depend on app '+d);
  if((m.kind==='core'||m.kind==='api')&&target.kind==='feature')errors.push(m.id+' must not depend on feature '+d);
  if(m.kind==='feature'&&target.kind==='feature')errors.push(m.id+' must depend on feature API, not implementation '+d);
 }
 const visiting=new Set(),done=new Set();function visit(id){if(visiting.has(id)){errors.push('Dependency cycle at '+id);return}if(done.has(id)||!byId.has(id))return;visiting.add(id);for(const d of byId.get(id).dependsOn)visit(d);visiting.delete(id);done.add(id)}
 for(const id of byId.keys())visit(id);return [...new Set(errors)];
}
if(process.argv[1]&&import.meta.url===pathToFileURL(process.argv[1]).href){const errors=checkGraph(JSON.parse(readFileSync(process.argv[2],'utf8')));console.log(JSON.stringify({errors},null,2));if(errors.length)process.exitCode=1;}
