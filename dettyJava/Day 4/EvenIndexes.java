import java.util.Scanner;

public class EvenIndexes {

public static void main (String [] args){

Scanner sc = new Scanner (System.in);

System.out.print("what do you have to say: ");

String userInput = sc.nextLine();

for(int count = 0; count < userInput.length(); count++) {

if (count % 2 == 0){

System.out.print(userInput.charAt(count) + " "); 

}

}

}

}