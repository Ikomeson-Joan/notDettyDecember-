
const prompt = require("prompt-sync")();

function Petals(timmyPetals, sarahPetals) {


if ((timmyPetals % 2 == 0 && sarahPetals % 2 != 0) || (timmyPetals % 2 != 0 && sarahPetals % 2 == 0)){

return "They're in love";
}

return "They're not in love";
}


timmyPetals = Number(prompt("Enter the number of Timmy's Petals: "));

sarahPetals = Number(prompt("Enter the number of Sarah's Petals: "));

console.log (Petals(timmyPetals, sarahPetals));
