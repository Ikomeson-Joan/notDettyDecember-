import java.util.Scanner;

public class ChristmasSong {

	public static String getChristmasDays (int days) {

		String wordDays = switch (days) {

			case 1 -> "first";
			case 2 -> "second";
			case 3 -> "third";
			case 4 -> "fourth";
			case 5 -> "fifth";
			case 6 -> "sixth";
			case 7 -> "seventh";
			case 8 -> "eighth";
			case 9 -> "ninth";
			case 10 -> "tenth";
			case 11 -> "eleventh";
			case 12 -> "twelfth";
			default -> "invalid";

		};

		return wordDays;

	}

	public static void getChristmasGifts (int number) {

		switch (number) {

			case 12 : System.out.println("Twelve drummers drumming,");
			case 11 : System.out.println("Eleven pipers piping,");
			case 10 : System.out.println("Ten lords a-leaping,");
			case 9 : System.out.println("Nine ladies dancing,");
			case 8 : System.out.println("Eight maids a-milking,");
			case 7 : System.out.println("Seven swans a-swimming,");
			case 6 : System.out.println("Six geese a-laying,");
			case 5 : System.out.println("Five gold rings,");
			case 4 : System.out.println("Four calling birds,");
			case 3 : System.out.println("Three French hens,");
			case 2 : System.out.println("Two turtle doves,");
			case 1 : 

				if (number == 1) {
					System.out.println("A partridge in a pear tree.");
				}

				else {
					System.out.println("and a partridge in a pear tree.");
				}

				break;
			default : System.out.println("invalid input"); break;

		}

}

	public static void main (String [] args) {

		for (int days = 1; days <= 12; days++) {

			System.out.print("On the " + getChristmasDays(days) + " day of Christmas");
			System.out.println(" my true love sent to me");
			getChristmasGifts(days);
			System.out.println();

		}

	}

}