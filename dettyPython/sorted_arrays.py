
def sorted_arrays (first_list, second_list):

	final_list = []
	first_list_index = 0
	second_list_index = 0
	checking_index = 0

	while (first_list_index < first_list.length and second_list_index < second_list.length):

		if (first_list [first_list_index] < second_list [second_list_index]):

			final_list.append(first_list [first_list_index])
			first_list_index ++

                

		else:

			final_list.push(second_list [second_list_index])
			second_list_index ++



		checking_index ++



	while (first_list_index < first_list.length): 

		final_list.push(first_list [first_list_index])
		first_list_index ++
		checking_index ++



	while (second_list_index < second_list.length):

		final_list.push(second_list [second_list_index])
		second_list_index ++
		checking_index ++



	return final_list




first_list = [1, 11, 29, 45, 103]
second_list = [3, 5, 7, 9]

print (sorted_arrays (first_list, second_list))