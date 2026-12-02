

userInput = 0

secretNumber = 23


while (secretNumber != userInput):

	userInput = int(input("Guess a number: "))


	if (userInput > secretNumber):

		print("Number is too high!! \nTry Again!")

	elif (userInput < secretNumber):

		print("Number is too low!! \nTry Again!")

	else:

		print("Finally, you're correct!!")



