
const prompt = require("prompt-sync")();
	

let balance = 1000;

		let atmMenu = `
		
List of menu functions

Press 1 to deposit
Press 2 to withdraw
Press 3 to check balance
Press 4 to exit the menu function

Enter your preferred option:  `;

console.log (atmMenu);
let atmMenuOption = Number(prompt("Enter your option: "));

while (atmMenuOption != 4){
switch (atmMenuOption) {

case 1: {
let deposit = Number(prompt("How much do you want to deposit: "));
balance += deposit;
console.log (atmMenu);
atmMenuOption = Number(prompt("Enter your option: "));

break;
}

case 2: {
let withdraw = Number(prompt("How much do you want to withdraw: "));
if (withdraw > balance) {
console.log("Insufficient funds!");
continue;
}
else {
balance -= withdraw;
console.log (atmMenu);
atmMenuOption = Number(prompt("Enter your option: "));

break;
}

}

case 3: {
console.log("Here's your balance : " + balance);
console.log (atmMenu);
atmMenuOption = Number(prompt("Enter your option: "));

break;
}

}

}


