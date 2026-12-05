import java.util.Scanner;

public class AtmSimulator{
	
public static void main(String[] args){

Scanner input = new Scanner(System.in);

int balance = 1000;

		String atmMenu = """
		
List of menu functions

Press 1 to deposit
Press 2 to withdraw
Press 3 to check balance
Press 4 to exit the menu function

Enter your preferred option:  """;

System.out.println(atmMenu);
int atmMenuOption = input.nextInt();

while (atmMenuOption != 4){
switch (atmMenuOption) {

case 1 -> {
System.out.print("How much do you want to deposit: ");
int deposit = input.nextInt();
balance += deposit;
System.out.println(atmMenu);
atmMenuOption = input.nextInt();
}

case 2 -> {
System.out.print("How much do you want to withdraw: ");
int withdraw = input.nextInt();
if (withdraw > balance) {
System.out.println("Insufficient funds!");
continue;
}
else {
balance -= withdraw;
System.out.println(atmMenu);
atmMenuOption = input.nextInt();

}
}

case 3 -> {
System.out.print("Here's your balance : " + balance);
System.out.println(atmMenu);
atmMenuOption = input.nextInt();
}

}

}

}

}