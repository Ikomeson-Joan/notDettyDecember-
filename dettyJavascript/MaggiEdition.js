const prompt = require("prompt-sync")();

function getChristmasDays(number) {

	switch (number) {
		case 1: return "first";
		case 2: return "second";
		case 3: return "third";
		case 4: return "fourth";
		case 5: return "fifth";
		case 6: return "sixth";
		case 7: return "seventh";
		case 8: return "eight";
		case 9: return "ninth";
		case 10: return "tenth";
		case 11: return "eleventh";
		case 12: return "twelfth";

	}
}

function getMaggiChristmasMenu (number) {

	switch (number) {
		case 12: console.log ("Twelve pieces of grilled chicken,");
		case 11: console.log ("Eleven portions of Ofada rice,");
		case 10: console.log ("Ten puff-puffs,");
		case 9: console.log ("Nine pieces of akara,");
		case 8: console.log ("Eight pieces of suya,");
		case 7: console.log ("Seven portions of moi moi,");
		case 6: console.log ("Six plates of fried rice,");
		case 5: console.log ("Five meat pies,");
		case 4: console.log ("Four peppered turkey,");
		case 3: console.log ("Three party jollof,");
		case 2: console.log ("Two gizdodo,");
		case 1: {
			if (number == 1) {
				console.log ("Fufu with egusi.");
			}
			else {
				console.log ("And fufu with egusi.");
			}
			break;
			}

	}

}

let christmasDay = Number (prompt("Enter a number between 1 and 12: "));

if (christmasDay >= 1 && christmasDay <= 12) {
	console.log (`On the ${getChristmasDays(christmasDay)} day of Christmas, my MAGGI gave to me:`);
	getMaggiChristmasMenu (christmasDay);
}