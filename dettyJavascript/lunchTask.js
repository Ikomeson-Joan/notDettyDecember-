const prompt = require ("prompt-sync")();

let number = [];

let counter = 0;
for( count = 0; count < count+1; count++) {


userInput = Number(prompt("Enter a number: "));

if (userInput == 22){ 
	break;

}

else if (userInput < 1 || userInput > 15){

console.log("Invalid input\n");
continue;

}

else if (userInput > 1 && userInput < 15){

number[count] = userInput;
counter++;

}

star = ""

for( i = 0; i < number[count]; i++){

star += "*"
}

console.log(star);

}

