
def finding_index (numbers):

	counter = 0
	value = 50

	while (counter < len(numbers)):

		if (numbers[counter] == value):

			return counter

		counter += 1

	return -1


numbers = [5, 20, 30, 99, 50, 45, 40]

print (finding_index (numbers ))