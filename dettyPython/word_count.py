

def word_count (sentence):

	word = ""
	initial_index = 0
	index = 0
	new_index = 0
	counter = 0
	initial_counter = 1
	count = 0

	while (initial_index < len(sentence)):

		if sentence[initial_index] == chr(32): 

			initial_counter += 1


		initial_index += 1


	new_word = [""] * initial_counter

	while (index < len (sentence)):

		if sentence[index] == chr(32):   

			new_word[new_index] = word

			new_index += 1

			word = ""

		else:

			word += sentence[index]

		index += 1
	
	new_word[new_index] = word

	for count in range (len (new_word)):

		if (len (new_word[count]) > 5):

			counter  += 1
		count  += 1



	return counter



user_input = "lists are dynamic and heterogeneous"

print (word_count (user_input))