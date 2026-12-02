const prompt = require("prompt-sync")();

function slicesPerBox (pizzaType){

switch (pizzaType) {

case "Sapa size":
return 4;
case "Small money":
return 6;
case "Big boys":
return 8;
case "Odogwu":
return 12;
default:
return 0;
}

}


function price (pizzaType) {

switch (pizzaType) {

case "Sapa size":
return 2500;
case "Small money":
return 2900;
case "Big boys":
return 4000;
case "Odogwu":
return 5200;
default:
return 0;

}

}


function boxesOfPizza(guest, slicesPerBox) {

let numberOfBoxes = 0;

if (guest % slicesPerBox != 0){
numberOfBoxes = Math.floor(guest / slicesPerBox) + 1;
}
else{
numberOfBoxes = guest / slicesPerBox;
}

return numberOfBoxes;

}

function leftOverSlices(boxesOfPizza, guest, slicesPerBox) {

let totalSlices = boxesOfPizza * slicesPerBox;
let numberOfLeftOverSlices = totalSlices - guest;

return numberOfLeftOverSlices;

}

function totalPrice(price, boxesOfPizza) {

let priceOfAllBoxes = price * boxesOfPizza;

return priceOfAllBoxes;

}



let guest = Number(prompt("Enter the number of guest: "));


let pizzaType = prompt("Enter your preferred pizza type: ");

price = price(pizzaType);
let slices = slicesPerBox (pizzaType);

let numberOfPizzaBoxes = boxesOfPizza(guest, slices);
let numberOfSlicesLeft = leftOverSlices(numberOfPizzaBoxes, guest, slices);
let priceOfAllPurchase = totalPrice(price, numberOfPizzaBoxes);

console.log ("Number of pizza boxes to buy: ", + numberOfPizzaBoxes);
console.log("Number Of slices left after serving: ", + numberOfSlicesLeft);
console.log("Price = " + priceOfAllPurchase);
