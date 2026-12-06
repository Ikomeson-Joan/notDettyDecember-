

user_input = input("what do you have to say: ");

count = 0

while (count < len(user_input)):

	if (count % 2 == 0):

		print (user_input[count], end = ' ')

	count +=1

