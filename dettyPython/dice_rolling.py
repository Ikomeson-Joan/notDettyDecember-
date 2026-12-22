import random

frequency = [0] * 13

print (f'Face{"Frequency" :>12}')

for roll in range (36_000_000):
	first_face = random.randrange(1, 7)
	second_face = random.randrange(1, 7)

	sum = first_face + second_face

	frequency [sum] += 1


for face in range (2, 13):

	print (f'{face :>3}{frequency [face] :>12}')
