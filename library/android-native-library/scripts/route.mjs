import {readFileSync} from 'node:fs';
const registry=JSON.parse(readFileSync(new URL('../registry/skills.json',import.meta.url),'utf8'));
const tokenize=s=>s.toLowerCase().match(/[a-z0-9]+(?:\+\+)?/g)||[];
const generic=new Set(['app','android','design','ui','layout','animation','motion','graphics','native','build','create','make','test','performance','code','state','size','user','component']);
const exactGpu={vulkan:/\bvulkan\b|\bspir-v\b/, 'opengl-es':/\b(opengl|gles|egl|glsl)\b/,agsl:/\b(agsl|runtimeshader)\b/,'gpu-resource-lifecycle':/\b(swapchain|egl|vulkan|context loss|device loss)\b/};
export function route(query,{limit=5,category=null}={}){
 if(!Number.isInteger(limit)||limit<1||limit>8)throw Error('limit 1..8');
 const q=query.toLowerCase(),words=new Set(tokenize(q));
 const candidates=registry.filter(s=>!category||s.id.startsWith(category+'/')).map(s=>{
  const name=s.id.split('/').at(-1),guard=exactGpu[name];
  if(guard&&!guard.test(q))return {...s,score:0};
  const keys=new Set(s.keywords.flatMap(tokenize));
  let score=0;for(const w of words)if(keys.has(w))score+=generic.has(w)?1:4;
  const phrase=name.replaceAll('-',' ');if(q.includes(phrase))score+=8;
  return {...s,score};
 }).filter(s=>s.score>=4).sort((a,b)=>b.score-a.score||a.id.localeCompare(b.id));
 return candidates.slice(0,limit).map(({id,path,score})=>({id,path,score}));
}
