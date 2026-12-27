def get_christmas_days (day):

	match (day):
		case 1: return "first"
		case 2: return "second"
		case 3: return "third"
		case 4: return "fourth"
		case 5: return "fifth"
		case 6: return "sixth"
		case 7: return "seventh"
		case 8: return "eight"
		case 9: return "ninth"
		case 10: return "tenth"
		case 11: return "eleventh"
		case 12: return "twelfth"


def get_maggi_christmas_menu (days):

	for count in range (days, 0, -1):

		match (count):
			case 12: print ("Twelve pieces of grilled chicken,")
			case 11: print ("Eleven portions of Ofada rice,")
			case 10: print ("Ten puff-puffs,")
			case 9: print ("Nine pieces of akara,")
			case 8: print ("Eight pieces of suya,")
			case 7: print ("Seven portions of moi moi,")
			case 6: print ("Six plates of fried rice,")
			case 5: print ("Five meat pies,")
			case 4: print ("Four peppered turkey,")
			case 3: print ("Three party jollof,")
			case 2: print ("Two gizdodo,")
			case 1: 
				if (days == 1):
					print ("Fufu with egusi.")
				else:
					print ("And fufu with egusi.")



christmas_day = int (input ("Enter a number between 1 and 12: "))

if (0 < christmas_day < 13):
	print ("On the", get_christmas_days(christmas_day), "day of Christmas, my MAGGI gave to me:")
	get_maggi_christmas_menu (christmas_day)