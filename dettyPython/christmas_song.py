

def get_christmas_days (days):

	match days: 

		case 1 : return "first"
		case 2 : return "second"
		case 3 : return "third"
		case 4 : return "fourth"
		case 5 : return "fifth"
		case 6 : return "sixth"
		case 7 : return "seventh"
		case 8 : return "eighth"
		case 9 : return "ninth"
		case 10 : return "tenth"
		case 11 : return "eleventh"
		case 12 : return "twelfth"
		case _ : return "invalid"

def get_christmas_gifts (number):

	for count in range (number, 0, -1):

		match (count): 

			case 12 : print("Twelve drummers drumming,")
			case 11 : print("Eleven pipers piping,")
			case 10 : print("Ten lords a-leaping,")
			case 9 : print("Nine ladies dancing,")
			case 8 : print("Eight maids a-milking,")
			case 7 : print("Seven swans a-swimming,")
			case 6 : print("Six geese a-laying,")
			case 5 : print("Five gold rings,")
			case 4 : print("Four calling birds,")
			case 3 : print("Three French hens,")
			case 2 : print("Two turtle doves,")
			case 1 : 
				if (number == 1):
					print("A partridge in a pear tree.")
			

				else: 
					print("and a partridge in a pear tree.")
			
			case _ : print("invalid input")

		

for number in range (1, 13):

	print("On the", get_christmas_days(number), "day of Christmas my true love sent to me")
	#print("")
	get_christmas_gifts(number)
	print()

		

	

