const prompt = require("prompt-sync")();


userInput = Number(prompt("Enter number: "));

let number = 1;

let count = 0;

while (number <= userInput){

let isPrime = true;

for (let divisor = 2; divisor <= number/2; divisor++){

if (number % divisor == 0){

isPrime = false;

break;

}

}

if (isPrime){

console.log (number);

}

number++;

count++;

}