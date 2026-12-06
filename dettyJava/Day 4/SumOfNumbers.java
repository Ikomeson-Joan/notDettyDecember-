import java.util.Scanner;

public class SumOfNumbers{

public static void main (String [] args){

Scanner sc = new Scanner (System.in);

for(int count = 1; count <= 100; count++) {

if (count % 5 == 0){

System.out.print(count + " "); 

}

}

}

}