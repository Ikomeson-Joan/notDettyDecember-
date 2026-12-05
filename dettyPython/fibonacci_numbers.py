

number = 0

secondNumber = 1

nextNumber = 0

while (nextNumber < 100):

	nextNumber = number + secondNumber

	number = secondNumber

	secondNumber = nextNumber

	print(number, sep=' ')





