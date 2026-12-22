import java.security.SecureRandom;
public class DiceRolling {

public static void main (String [] args) {

SecureRandom randomNumbers = new SecureRandom();

System.out.printf ("%s%13s%n", "Sum", "Frequency");

int [] frequency = new int [13];

int sum = 0;


for (int roll = 1; roll <= 36_000_000; roll++) {

int firstRoll = 1 + randomNumbers.nextInt(6);

int secondRoll = 1 + randomNumbers.nextInt(6);

sum = firstRoll + secondRoll;

++frequency [sum];

}

for (int loop = 2; loop <= 12; loop++) {

System.out.printf ("%2d%13d%n", loop, frequency [loop]);

}

}

}