const prompt = require ("prompt-sync")();

	function getChristmasDays (days) {

		switch (days) {

			case 1 : return "first"; 
			case 2 : return "second";
			case 3 : return "third";
			case 4 : return "fourth";
			case 5 : return "fifth";
			case 6 : return "sixth";
			case 7 : return "seventh";
			case 8 : return "eighth";
			case 9 : return "ninth";
			case 10 : return "tenth";
			case 11 : return "eleventh";
			case 12 : return "twelfth";
			default :  return "invalid";

		}

	}

	function getChristmasGifts (number) {

		switch (number) {

			case 12 : console.log("Twelve drummers drumming,")
			case 11 : console.log("Eleven pipers piping,")
			case 10 : console.log("Ten lords a-leaping,")
			case 9 : console.log("Nine ladies dancing,")
			case 8 : console.log("Eight maids a-milking,")
			case 7 : console.log("Seven swans a-swimming,")
			case 6 : console.log("Six geese a-laying,")
			case 5 : console.log("Five gold rings,")
			case 4 : console.log("Four calling birds,")
			case 3 : console.log("Three French hens,")
			case 2 : console.log("Two turtle doves,")
			case 1 : 

				if (number == 1) {
					console.log("A partridge in a pear tree.")
				}

				else {
					console.log("and a partridge in a pear tree.")
				}
		}

	}


	for (let days = 1; days <= 12; days++) {

		console.log("On the " + getChristmasDays(days) + " day of Christmas my true love sent to me")
		getChristmasGifts(days)
		console.log()

	}