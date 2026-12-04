	
balance = 1000

def atm_simulator (atm_menu):
			 """
		
List of menu functions

Press 1 to deposit
Press 2 to withdraw
Press 3 to check balance
Press 4 to exit the menu function

Enter your preferred option:  """

print (atm_menu)
atm_menu_option = int(input("Enter your option: "))

while (atm_menu_option != 4):
	match (atm_menu_option):

		case 1: 
			deposit = int(input("How much do you want to deposit: "))
			balance += deposit;
			print (atm_menu);
			atm_menu_option = int(input("Enter your option: "))

			break
				

		case 2: 
			withdraw = int(input("How much do you want to withdraw: "))
			if (withdraw > balance):
				print("Insufficient funds!")
				continue
				
			else:
				balance -= withdraw
				print (atm_menu)
				atm_menu_option = int(input("Enter your option: "))

				break

		case 3: 
			print("Here's your balance : " + balance);
			print (atm_menu);
			atm_menu_option = int(input("Enter your option: "));

			break

