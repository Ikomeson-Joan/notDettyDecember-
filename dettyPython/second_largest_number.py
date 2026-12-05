
def second_largest_number (numbers):

	largest = numbers [0]
	counter = 1
	second_largest = 0

	while (counter < len(numbers)):

		if (largest <= numbers[counter]):

			second_largest = largest
			largest = numbers[counter]

		elif (largest > numbers[counter] and second_largest < numbers[counter]):

			largest = largest
			second_largest = numbers[counter]

		counter += 1

	return second_largest


numbers = [5, 6, 1, 4, 99, 65, 45, 4]

print (second_largest_number (numbers))