const prompt = require("prompt-sync")();



let userInput = prompt("what do you have to say: ");

for(let count = 0; count < userInput.length; count++) {

if (count % 2 == 0){

console.log(userInput.charAt(count)); 

}

}