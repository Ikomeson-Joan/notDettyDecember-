import random

frequency = [0] * 13

print (f'Sum{"Frequency" :>12}')

for roll in range (36_000_000):
	first_face = random.randrange(1, 7)
	second_face = random.randrange(1, 7)

	total = first_face + second_face

	frequency [total] += 1


for dice in range (2, 13):

	print (f'{dice :>3}{frequency [dice] :>12}')
