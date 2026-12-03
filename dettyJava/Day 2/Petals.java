import java.util.Scanner;

public class Task {

public static boolean Petals(int timmyPetals, int sarahPetals) {

boolean isInLove = false;

if ((timmyPetals % 2 == 0 && sarahPetals % 2 != 0) || (timmyPetals % 2 != 0 && sarahPetals % 2 == 0)){

return "They're in love;

}

return "They're not in love;

}

public static void main (String [] args) {

Scanner sc = new Scanner(System.in);

System.out.print ("Timmy's number: ");
int timmyPetals = sc.nextInt();

System.out.print ("Sarah's number: ");
int sarahPetals = sc.nextInt();

System.out.println (Petals(timmyPetals, sarahPetals));

}


}