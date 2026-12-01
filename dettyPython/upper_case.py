def upper_case (word):

	upper_letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
	lower_letters = "abcdefghijklmnopqrstuvwxyz"

	new_word = ""

	for letter in word:

		if letter in lower_letters:

			new_word += upper_letters[lower_letters.index(letter)]

		else:

			new_word += letter

	return new_word


print(upper_case("the lord is good"))