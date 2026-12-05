import {existsSync,readFileSync,mkdirSync,cpSync,renameSync,rmSync,readdirSync} from 'node:fs';
import {resolve,join,dirname} from 'node:path';import {homedir} from 'node:os';
const args=process.argv.slice(2),opt=k=>args[args.indexOf(k)+1];const host=opt('--host');
const hosts=JSON.parse(readFileSync(new URL('../integrations/hosts.json',import.meta.url),'utf8'));
if(!args.includes('--host')||!Object.hasOwn(hosts,host))throw Error('Unknown/missing host');
if(args.includes('--global')===args.includes('--target')||args.includes('--target')&&!opt('--target'))throw Error('Choose --global or --target PROJECT');
const target=args.includes('--global')?homedir():resolve(opt('--target'));
const folder=hosts[host],name='android-native-library',src=resolve('distributions',host),dest=join(target,folder,name);
const entries=[{src:join(src,folder,name),dest}];const agentFolders={codex:'.codex/agents','claude-code':'.claude/agents',kiro:'.kiro/agents'};
if(agentFolders[host])for(const f of readdirSync(join(src,agentFolders[host])).filter(f=>f.startsWith('anl-')))entries.push({src:join(src,agentFolders[host],f),dest:join(target,agentFolders[host],f)});
for(const e of entries)if(existsSync(e.dest)||existsSync(e.dest+'.installing'))throw Error('Refusing overwrite: '+e.dest);
const installed=[],staged=[];
try{
 for(const e of entries){mkdirSync(dirname(e.dest),{recursive:true});const tmp=e.dest+'.installing';staged.push(tmp);cpSync(e.src,tmp,{recursive:true,errorOnExist:true,force:false});}
 for(const e of entries){if(existsSync(e.dest))throw Error('Destination appeared: '+e.dest);renameSync(e.dest+'.installing',e.dest);installed.push(e.dest)}
}catch(e){for(const p of staged)rmSync(p,{recursive:true,force:true});for(const p of installed)rmSync(p,{recursive:true,force:true});throw e}
console.log('Installed '+entries.length+' paths to '+target);
