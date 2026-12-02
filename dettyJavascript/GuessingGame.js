const prompt = require("prompt-sync")();


let userInput = 0;

let secretNumber = 23;

while (secretNumber != userInput) {

userInput = Number(prompt("Guess a number: "));

if (userInput > secretNumber){

console.log("Number is too high!! \nTry Again!");

}

else if (userInput < secretNumber){

console.log("Number is too low!! \nTry Again!");

}

else {

console.log("Finally, you're correct!!");

}

}