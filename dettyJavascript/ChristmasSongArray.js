
	let christmasDay = ["first", "second", "third", "fourth", "fifth", "sixth", "seventh", "eighth", "ninth", "tenth", "eleventh", "twelfth"]

	let gifts = [
		"and a partridge in a pear tree.",
		"Two turtle doves,",
		"Three French hens,",
		"Four calling birds,",
		"Five gold rings,",
		"Six geese a-laying,",
		"Seven swans a-swimming,",
		"Eight maids a-milking,",
		"Nine ladies dancing,",
		"Ten lords a-leaping,",
		"Eleven pipers piping,",
		"Twelve drummers drumming,",

		]

	//gifts [0] = "and a partridge in a pear tree.";

	for (let days = 0; days < 12; days++){

		console.log("On the " + christmasDay[days] + " day of Christmas, my true love sent to me");

		for (let count = days; count >= 0; count--) {

			if (days == 0){
				console.log("A partridge in a pear tree."); 
			}

			else {
				console.log(gifts[count]);
			}

		}

		console.log();
	}