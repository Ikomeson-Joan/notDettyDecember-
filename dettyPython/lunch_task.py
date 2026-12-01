	
array = []
counter = 0

while True:

	number = int(input("Enter a number: "))

	if (number == 22):

		break

	elif (number < 1 or number > 15):

		print('Invalid Input')
		continue

	else:

		array += [number]
		
	counter += 1
	
	for index in range (number):

		print ('*', end = "")

	print()
