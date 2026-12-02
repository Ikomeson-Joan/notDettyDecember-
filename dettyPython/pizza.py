
def slices_per_box(pizza_type):

	match (pizza_type):

		case "Sapa size":
			return 4
		case "Small money":
			return 6
		case "Big boys":
			return 8
		case "Odogwu":
			return 12
		case _:
			return 0



def price(pizza_type):

	match (pizza_type):

		case "Sapa size":
			return 2500
		case "Small money":
			return 2900
		case "Big boys":
			return 4000
		case "Odogwu":
			return 5200
		case _:
			return 0






def boxes_of_pizza(slices, guest):

	number_of_boxes = 0
	#slices_per_box = int(slices)
	guest = int(guest)

	if (guest % slices != 0):
		number_of_boxes = (guest // slices) + 1

	else:
		number_of_boxes = guest // slices


	return number_of_boxes



def left_over_slices(boxes_of_pizza,  guest,  slices_per_box):

	total_slices = boxes_of_pizza * slices
	number_of_left_over_slices = total_slices - int(guest)

	return number_of_left_over_slices



def total_price(price,  boxes_of_pizza): 

	price_of_all_boxes = price * boxes_of_pizza

	return price_of_all_boxes




guest = int(input ("Enter the number of guest: "))
pizza_type = input ("Enter your preferred pizza type: ")

price = price(pizza_type)
slices = slices_per_box(pizza_type)
number_of_pizza_boxes = boxes_of_pizza(slices, guest)
number_of_slices_left = left_over_slices(number_of_pizza_boxes, guest, slices)
price_of_all_purchase = total_price(price, number_of_pizza_boxes)

print ("Number of pizza boxes to buy: ", + number_of_pizza_boxes)
print ("Number Of slices left after serving: ", + number_of_slices_left)
print ("Price: ", + price_of_all_purchase)
