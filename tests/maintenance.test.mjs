import test from 'node:test';
import assert from 'node:assert/strict';
import {mkdtempSync,mkdirSync,writeFileSync,readFileSync,rmSync} from 'node:fs';
import {tmpdir} from 'node:os';import {join} from 'node:path';
import {audit} from '../library/android-native-library/scripts/audit-codebase.mjs';
import {checkGraph} from '../library/android-native-library/scripts/check-module-graph.mjs';
import {route} from '../library/android-native-library/scripts/route.mjs';
test('audit is read-only and excludes generated and theme tokens',()=>{
 const dir=mkdtempSync(join(tmpdir(),'anl-audit-'));try{
 for(const folder of ['feature','core/theme','build'])mkdirSync(join(dir,folder),{recursive:true});
 const content='import androidx.compose.ui.graphics.Color\n@Composable fun Screen(){ val c=Color(0xFF123456); val width=13.dp; val pad=24.dp }\nprivate fun orphan() = 1\n'+'//'.padEnd(200,'x');
 writeFileSync(join(dir,'feature/A.kt'),content);writeFileSync(join(dir,'feature/B.kt'),content);writeFileSync(join(dir,'core/theme/Tokens.kt'),content);writeFileSync(join(dir,'build/Generated.kt'),content);
 const r=audit(dir);assert.equal(r.scanned,3);assert(r.findings.some(f=>f.kind==='exact-file-clone'));assert(r.findings.some(f=>f.kind==='off-grid-dimension'));assert(r.findings.some(f=>f.kind==='private-symbol-no-text-reference'));assert(!r.findings.some(f=>f.kind==='raw-color'&&f.path.startsWith('core/')));assert.equal(readFileSync(join(dir,'feature/A.kt'),'utf8'),content);assert(audit(dir,{maxFiles:1}).limited);
 }finally{rmSync(dir,{recursive:true,force:true})}
});
test('graph validates layer directions and cycles',()=>{
 const valid={modules:[{id:'app',kind:'app',dependsOn:['feature']},{id:'feature',kind:'feature',dependsOn:['core']},{id:'core',kind:'core',dependsOn:[]}]};
 assert.deepEqual(checkGraph(valid),[]);valid.modules[2].dependsOn=['feature'];const e=checkGraph(valid);assert(e.some(x=>x.includes('must not depend on feature')));assert(e.some(x=>x.includes('cycle')));
});
test('maintenance routing',()=>{for(const [q,id] of [['dead code unused orphan resources','quality/dead-code-audit'],['duplicate redundant repeated logic','quality/duplicate-code-audit'],['central color tokens theme shared widgets','design/centralized-design-system'],['modular architecture dependency core feature','engineering/modular-architecture'],['unused gradle dependency version catalog','quality/dependency-hygiene']])assert(route(q).some(x=>x.id===id),id);});
