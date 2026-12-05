import java.util.Scanner;

public class Task {

public static void main (String [] args){

Scanner sc = new Scanner (System.in);

System.out.print("Enter number: ");

int userInput = sc.nextInt();

int number = 1;

int count = 0;

while (number <= userInput){

boolean isPrime = true;

for (int divisor = 2; divisor <= number/2; divisor++){

if (number % divisor == 0){

isPrime = false;

break;

}

}

if (isPrime){

System.out.print (number + " ");

}

number++;

count++;

}

}

}