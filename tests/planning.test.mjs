import test from 'node:test';import assert from 'node:assert/strict';import {plan} from '../library/android-native-library/scripts/plan.mjs';
const task=(id,owns,dependsOn=[])=>({id,role:'android-engineer',goal:'Implement assigned feature',owns,dependsOn,skills:['engineering/compose'],acceptance:['Compiles']});
test('parallel independent waves and dependent integration',()=>{assert.deepEqual(plan([task('a',['ui']),task('b',['data']),task('c',['integration'],['a','b'])]).waves,[['a','b'],['c']])});
test('reject unrelated transcript, unknown role, excessive skills and path escape',()=>{
 assert.throws(()=>plan([{...task('a',['ui']),conversation:'whole parent chat'}]),/field/);
 assert.throws(()=>plan([{...task('a',['ui']),role:'imaginary'}]),/role/);
 assert.throws(()=>plan([{...task('a',['ui']),skills:Array(9).fill('engineering/compose')}]),/budget/);
 assert.throws(()=>plan([task('a',['..'])]),/Unsafe/);
 assert.throws(()=>plan([{...task('a',['ui']),skills:['unregistered/skill']}]),/Unknown skill/);
});
test('reject long shared contract and overlapping assignments',()=>{assert.throws(()=>plan([{...task('a',['ui']),contractExcerpt:'x'.repeat(6001)}]),/budget/);assert.throws(()=>plan([task('a',['ui']),task('b',['ui/main.kt'])]),/Overlapping/)});
