import java.util.Scanner;

public class GuessingGame {

public static void main (String [] args){

Scanner sc = new Scanner (System.in);

int userInput = 0;

int secretNumber = 23;

while (secretNumber != userInput) {

System.out.print("Guess a number: ");

userInput = sc.nextInt();

if (userInput > secretNumber){

System.out.println("Number is too high!! \nTry Again!");

}

else if (userInput < secretNumber){

System.out.println("Number is too low!! \nTry Again!");

}

else {

System.out.println("Finally, you're correct!!");

}


}

}

}

