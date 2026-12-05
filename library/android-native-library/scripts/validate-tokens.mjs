import {readFileSync} from 'node:fs';
export function validateTokens(contract){
 const errors=[];const valid=n=>Number.isInteger(n)&&n>=0&&(n%4===0||n%6===0||n%8===0);
 for(const group of ['spacing','radius','dimensions']){
  const values=contract[group];if(!values||typeof values!=='object'||Array.isArray(values)){errors.push(group+': expected semantic token map');continue}
  for(const [key,v] of Object.entries(values)){if(!valid(v))errors.push(group+'.'+key+': expected nonnegative 4/6/8 multiple')}
 }
 if(!(contract.dimensions?.minimumTouchTarget>=48))errors.push('Minimum touch target below 48dp');
 return errors;
}
if(process.argv[1]&&process.argv[1].endsWith('validate-tokens.mjs')){const errors=validateTokens(JSON.parse(readFileSync(process.argv[2],'utf8')));if(errors.length){console.error(errors.join('\n'));process.exitCode=1}else console.log('Design tokens valid');}
