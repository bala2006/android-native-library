import {readFileSync} from 'node:fs';
import {validatePackets} from './packet.mjs';
const read=p=>JSON.parse(readFileSync(new URL('../registry/'+p,import.meta.url),'utf8'));
const roleIds=new Set(read('agents.json').map(x=>x.id)),skillIds=new Set(read('skills.json').map(x=>x.id));
const keys=new Set(['id','role','goal','owns','dependsOn','skills','acceptance','contractExcerpt','checks','readOnly','dependencyResults']);
const stringList=(v,max)=>Array.isArray(v)&&v.length<=max&&v.every(x=>typeof x==='string'&&x.length>0&&x.length<=1000);
export function plan(packets){
 if(!Array.isArray(packets)||packets.length<1||packets.length>32)throw Error('Expected 1..32 bounded tasks');
 for(const p of packets){
  if(Object.keys(p).some(k=>!keys.has(k)))throw Error('Unknown or unbounded packet field');
  if(typeof p.id!=='string'||!p.id.match(/^[a-zA-Z0-9_-]{1,64}$/)||!roleIds.has(p.role))throw Error('Invalid task or role');
  if(typeof p.goal!=='string'||p.goal.length<1||p.goal.length>2000)throw Error('Invalid goal');
  if(!stringList(p.owns,16)||!stringList(p.dependsOn,16)||!stringList(p.skills,8)||!stringList(p.acceptance,12)||!p.acceptance.length)throw Error('Invalid packet list or budget');
  if(p.skills.some(x=>!skillIds.has(x)))throw Error('Unknown skill');
  for(const k of ['checks','readOnly','dependencyResults'])if(p[k]!==undefined&&!stringList(p[k],16))throw Error('Invalid '+k);
  if(p.contractExcerpt!==undefined&&(typeof p.contractExcerpt!=='string'||p.contractExcerpt.length>6000))throw Error('Contract excerpt exceeds budget');
  if(JSON.stringify(p).length>14000)throw Error('Task packet exceeds character budget');
 }
 const ordered=validatePackets(packets);const waves=[];const level=new Map();
 for(const id of ordered){const p=packets.find(x=>x.id===id);const n=p.dependsOn.length?1+Math.max(...p.dependsOn.map(x=>level.get(x))):0;level.set(id,n);(waves[n]??=[]).push(id)}
 return {waves,packets:ordered.map(id=>packets.find(x=>x.id===id))};
}
if(process.argv[1]?.endsWith('plan.mjs'))console.log(JSON.stringify(plan(JSON.parse(readFileSync(process.argv[2],'utf8'))),null,2));
