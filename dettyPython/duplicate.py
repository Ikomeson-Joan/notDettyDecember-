
def remove_duplicate_in(numbers):

	numbers = sorted(numbers)
	digit = numbers[0]
	not_duplicate = [digit]

	for number in numbers:
                        
		if (digit != number):
                
			not_duplicate.append(number)
			digit = number

	return not_duplicate

        
numbers = [1, 2, 2, 3, 1, 1]
        
print (remove_duplicate_in(numbers))
    
