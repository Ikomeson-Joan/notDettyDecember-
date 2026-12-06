

public class FibonacciNumbers {

public static void main(String[] args) {

int number = 0;

int secondNumber = 1;

int nextNumber = 0;

for (int count = 1; nextNumber < 100; count++){

nextNumber = number + secondNumber;

number = secondNumber;

secondNumber = nextNumber;

System.out.print(number + ", ");

}

}

}