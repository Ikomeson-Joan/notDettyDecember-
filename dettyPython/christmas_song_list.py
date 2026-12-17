

christmas_day = ["first", "second", "third", "fourth", "fifth", "sixth", "seventh", "eighth", "ninth", "tenth", "eleventh", "twelfth"]	

gifts = [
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

#gifts [0] = "and a partridge in a pear tree."	

for count in range (12):

	print("On the " + christmas_day[count] + " day of Christmas, my true love sent to me")	

	for number in range (count, -1, -1):
	#number = count
	#while (number >= 0):

		if (count == 0):
			print("A partridge in a pear tree.")	 
				
		else:
			print(gifts[number])

		number -= 1	

	print()	
		

	

