public class FindingIndex {

public static int FindIndex (int [] numbers) {

int counter = 0;
int value = 50;

while (counter < numbers.length) {

if (numbers[counter] == value) {

return counter;

}

counter ++;

}

return -1;

}


public static void main (String [] args){

int [] numbers = {5, 20, 30, 99, 50, 45, 40};

System.out.println (FindIndex (numbers));

}

}