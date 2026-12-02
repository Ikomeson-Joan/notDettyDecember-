public class Wages {

public static int SuccessfulDelivery (int number) {

int wages = 5000;

int amount = 0;

int collectionRate = number;

if (collectionRate >= 70) {

amount = 500;

}

else if (collectionRate >= 60) {

amount = 250;

}

else if (collectionRate >= 50) {

amount = 200;

}

else {

amount = 160;

}

return wages += (number*amount);

}


public static void main (String [] args) {

int number = 80;

System.out.println(SuccessfulDelivery (number));

}
}