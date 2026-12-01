import java.util.Scanner;

public class Task {

public static void main (String [] args){

Scanner sc = new Scanner (System.in);

//stem.out.print("Enter number: ");

//t userInput = sc.nextInt();

int [] number = new int [1000];
// (userInput != 22){ 
int counter = 0;
for(int count = 0; count < count+1; count++) {

System.out.print("Enter number: "); 

int userInput = sc.nextInt();

if (userInput == 22){ 
	break;

}

else if (userInput < 1 || userInput > 15){

System.out.print("Invalid input\n");
continue;

}

else if (userInput > 1 && userInput < 15){

number[count] = userInput;
counter++;

}


for(int i = 0; i < number[count]; i++){

System.out.print("*");

}
System.out.println();

}


}

}
