public class NegativeNumbers {

public static int Number (int [] numbers) {

int negativeNumbers = 0;

int counter = 0;

for (int count = 0; count < numbers.length; count++) {

if (numbers[count] < 0) {

negativeNumbers ++;

}

counter ++;

}

return negativeNumbers;
}

public static void main (String [] args) {

int [] numbers = {1, -2, 4, 5, -7, -3, 2};

System.out.println(Number(numbers));

}

}

