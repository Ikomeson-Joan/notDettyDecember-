def calculate_wages (number_of_successful_delivery):

	wages = 5000 

	amount = 0

	collectionRate = number_of_successful_delivery

	if (collectionRate >= 70) :

		amount = 500
		wages += (number_of_successful_delivery*amount)

	elif (collectionRate >= 60) :

		amount = 250
		wages += (number_of_successful_delivery*amount)

	elif (collectionRate >= 50) :

		amount = 200
		wages += (number_of_successful_delivery*amount)

	else :

		amount = 160
		wages += (number_of_successful_delivery*amount)

	return wages



print (calculate_wages (80))