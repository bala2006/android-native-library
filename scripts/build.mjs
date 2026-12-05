import {readdirSync,readFileSync,writeFileSync,mkdirSync,cpSync,rmSync} from 'node:fs';import {resolve,join,dirname} from 'node:path';const root=resolve('library/android-native-library');const read=p=>JSON.parse(readFileSync(p,'utf8'));const write=(p,v)=>{mkdirSync(dirname(p),{recursive:true});writeFileSync(p,JSON.stringify(v,null,2)+'\n')};const cats=readdirSync(join(root,'skills')).sort();const all=[];for(const c of cats){const a=readdirSync(join(root,'skills',c)).sort().map(s=>read(join(root,'skills',c,s,'skill.json')));write(join(root,'registry/categories',c+'.json'),a);all.push(...a)}write(join(root,'registry/index.json'),{categories:cats.map(id=>({id,path:'registry/categories/'+id+'.json'}))});write(join(root,'registry/skills.json'),all);write(join(root,'registry/agents.json'),readdirSync(join(root,'agents')).sort().map(f=>({id:f.slice(0,-3),path:'agents/'+f})));let modules=[];try{modules=readdirSync(join(root,'modules')).sort().map(m=>read(join(root,'modules',m,'module.json')))}catch(e){if(e.code!=='ENOENT')throw e}write(join(root,'registry/modules.json'),modules);for(const [host,dir] of Object.entries(read('integrations/hosts.json'))){const dest=resolve('distributions',host,dir,'android-native-library');rmSync(dest,{recursive:true,force:true});mkdirSync(dirname(dest),{recursive:true});cpSync(root,dest,{recursive:true});}console.log('Generated '+all.length+' guides');

import {renameSync} from 'node:fs';
const agentFolders={codex:'.codex/agents','claude-code':'.claude/agents',kiro:'.kiro/agents'};
const roleFiles=readdirSync(join(root,'agents')).sort();
const ids=roleFiles.map(f=>'anl-'+f.slice(0,-3));
for(const [host,dir] of Object.entries(read('integrations/hosts.json'))){
    const dest=resolve('distributions',host,dir,'android-native-library');
    // One discoverable root; nested guides are plain references.
    for(const c of cats)for(const s of readdirSync(join(dest,'skills',c))){
        const folder=join(dest,'skills',c,s);renameSync(join(folder,'SKILL.md'),join(folder,'GUIDE.md'));
        const meta=read(join(folder,'skill.json'));meta.path=meta.path.replace(/SKILL\.md$/,'GUIDE.md');write(join(folder,'skill.json'),meta);
    }
    for(const f of ['registry/skills.json',...cats.map(c=>'registry/categories/'+c+'.json')]){
        const p=join(dest,f);write(p,read(p).map(s=>({...s,path:s.path.replace(/SKILL\.md$/,'GUIDE.md')})));
    }
    if(!agentFolders[host])continue;
    const a=resolve('distributions',host,agentFolders[host]);mkdirSync(a,{recursive:true});
    for(const f of roleFiles){
        const id='anl-'+f.slice(0,-3),raw=readFileSync(join(root,'agents',f),'utf8'),description=raw.match(/^description: (.+)$/m)[1];
        const prompt=raw.split('---').slice(2).join('---').trim()+'\nLocate the installed android-native-library root; read only task-selected guides. Never assume context isolation: invoke a new host subagent where supported.';
        if(host==='kiro')write(join(a,id+'.json'),{name:id,description,tools:['read','write','shell',...(id==='anl-director'?ids.filter(x=>x!==id).map(x=>'subagent/'+x):[])],includePowers:false,resources:['skill://android-native-library'],prompt});
        if(host==='codex')writeFileSync(join(a,id+'.toml'),'name = '+JSON.stringify(id)+'\ndescription = '+JSON.stringify(description)+'\ndeveloper_instructions = '+JSON.stringify(prompt)+'\n');
        if(host==='claude-code')writeFileSync(join(a,id+'.md'),'---\nname: '+id+'\ndescription: '+JSON.stringify(description)+'\n---\n'+prompt+'\n');
    }
}
