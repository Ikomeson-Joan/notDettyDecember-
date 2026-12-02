import java.util.Scanner;
public class Pizza {

public static void main (String [] args) {

Scanner sc = new Scanner (System.in);

System.out.print ("Enter the number of guest: ");
int guest = sc.nextInt();
sc.nextLine();

System.out.print ("Enter your preferred pizza type: ");
String pizzaType = sc.nextLine();

int price = price(pizzaType);
int slices = slicesPerBox(pizzaType);

int numberOfPizzaBoxes = boxesOfPizza(guest, slices);
int numberOfSlicesLeft = leftOverSlices(numberOfPizzaBoxes, guest, slices);
int priceOfAllPurchase = totalPrice(price, numberOfPizzaBoxes);

System.out.println("Number of pizza boxes to buy = " + numberOfPizzaBoxes);
System.out.println("Number Of slices left after serving = " + numberOfSlicesLeft);
System.out.println("Price = " + priceOfAllPurchase);

}


public static int slicesPerBox(String pizzaType){

switch (pizzaType) {

case "Sapa size":
return 4;
case "Small money":
return 6;
case "Big boys":
return 8;
case "Odogwu":
return 12;
default:
return 0;
}

}


public static int price(String pizzaType) {

switch (pizzaType) {

case "Sapa size":
return 2500;
case "Small money":
return 2900;
case "Big boys":
return 4000;
case "Odogwu":
return 5200;
default:
return 0;

}

}


public static int boxesOfPizza(int guest, int slicesPerBox) {

int numberOfBoxes = 0;

if (guest % slicesPerBox != 0){
numberOfBoxes = (guest / slicesPerBox) + 1;
}
else{
numberOfBoxes = guest / slicesPerBox;
}

return numberOfBoxes;

}

public static int leftOverSlices(int boxesOfPizza, int guest, int slicesPerBox) {

int totalSlices = boxesOfPizza * slicesPerBox;
int numberOfLeftOverSlices = totalSlices - guest;

return numberOfLeftOverSlices;

}

public static int totalPrice(int price, int boxesOfPizza) {

int priceOfAllBoxes = price * boxesOfPizza;

return priceOfAllBoxes;

}



}