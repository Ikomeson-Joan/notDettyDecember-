

user_input = int(input("Enter number: "))

number = 1

count = 0

while (number <= user_input):

	is_prime = True

	check_number = number // 2

	divisor = 2

	while (divisor <= check_number):

		if (number % divisor == 0):

			is_prime = False

			break

		divisor += 1

	if (is_prime):

		print (number, end=' ')

	number += 1

	count += 1

