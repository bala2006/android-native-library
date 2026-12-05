import {route} from './route.mjs';
console.log(JSON.stringify(route(process.argv.slice(2).join(' ')),null,2));
