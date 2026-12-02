

def petals(timmy_petals, sarah_petals):


	if (timmy_petals % 2 == 0 and sarah_petals % 2 != 0) or (timmy_petals % 2 != 0 and sarah_petals % 2 == 0):

		return "They're in love"
	
	else:
		return "They're not in love"
	


timmy_petals = int(input("Timmy's number: "))

sarah_petals = int(input ("Sarah's number: "))

print (petals(timmy_petals, sarah_petals))


