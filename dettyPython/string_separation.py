def Sentence(words):

	count = 1
	index = 0
	newIndex = 0
	newWord = ""

	while index < len(words):
		if words[index] == chr(32):   

#040 in Java = 32 = space
			count += 1
		index += 1

	sentence = [""] * count

	for index in range(len(words)):

		if words[index] == chr(32):
			sentence[newIndex] = newWord
			newWord = ""
			newIndex += 1

		else:
			newWord += words[index]

	sentence[newIndex] = newWord
	return sentence

userInput = "I love programming"
print(Sentence(userInput))