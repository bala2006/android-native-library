import test from 'node:test';import assert from 'node:assert/strict';import {readFileSync} from 'node:fs';import {route} from '../library/android-native-library/scripts/route.mjs';
const cases=JSON.parse(readFileSync('evaluations/routing-cases.json','utf8'));
for(const {query,expected} of cases)test('candidate recall: '+query,()=>assert(route(query).some(x=>x.id===expected),'Expected '+expected+' in top five'));
