def negative_numbers (numbers):

	count_negative_numbers = 0
	counter = 0

	for count in range(len(numbers)):

		if numbers[count] < 0:

			count_negative_numbers += 1
			counter += 1


	return count_negative_numbers

numbers = [1, -2, 4, 5, -7, -3, 2]
print(negative_numbers (numbers))
