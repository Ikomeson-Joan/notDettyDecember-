
const Wages = function (number) {

let wages = 5000;

let amount = 0;

let collectionRate = number;

if (collectionRate >= 70) {

amount = 500;

}

else if (collectionRate >= 60) {

amount = 250;

}

else if (collectionRate >= 50) {

amount = 200;

}

else {

amount = 160;

}

return wages += (number*amount);

}

console.log (Wages (80));