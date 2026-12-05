public class SecondLargestNumber {

public static int LargeNumber (int [] numbers) {

int largest = numbers [0];
int counter = 1;
int secondLargest = 0;

while (counter < numbers.length) {

if (largest <= numbers[counter]) {

secondLargest = largest;
largest = numbers[counter];

}

else if (largest > numbers[counter] && secondLargest < numbers[counter]){

largest = largest;
secondLargest = numbers[counter];


}

counter ++;

}

return secondLargest;

}

public static void main (String [] args){

int [] numbers = {5, 6, 1, 4, 99, 65, 45, 4};

System.out.println (LargeNumber (numbers));

}

}