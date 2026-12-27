import java.util.Scanner;
public class MaggiEdition {

	public static void getChristmasDays (int days){

		switch (days) {

			case 1: System.out.print ("first");
				break;
			case 2: System.out.print ("second");
				break;
			case 3: System.out.print ("third");
				break;
			case 4: System.out.print ("fourth");
				break;
			case 5: System.out.print ("fifth");
				break;
			case 6: System.out.print ("sixth");
				break;
			case 7: System.out.print ("seventh");
				break;
			case 8: System.out.print ("eight");
				break;
			case 9: System.out.print ("ninth");
				break;
			case 10: System.out.print ("tenth");
				break;
			case 11: System.out.print ("eleventh");
				break;
			case 12: System.out.print ("twelfth");
				break;

		}

	}

	public static void getMaggiChristmasMenu (int days) {

		switch (days) {
		case 12: System.out.println ("Twelve pieces of grilled chicken,");
		case 11: System.out.println ("Eleven portions of Ofada rice,");
		case 10: System.out.println ("Ten puff-puffs,");
		case 9: System.out.println ("Nine pieces of akara,");
		case 8: System.out.println ("Eight pieces of suya,");
		case 7: System.out.println ("Seven portions of moi moi,");
		case 6: System.out.println ("Six plates of fried rice,");
		case 5: System.out.println ("Five meat pies,");
		case 4: System.out.println ("Four peppered turkey,");
		case 3: System.out.println ("Three party jollof,");
		case 2: System.out.println ("Two gizdodo,");
		case 1: {
			if (days == 1) {
				System.out.println ("Fufu with egusi.");
			}
			else {
				System.out.println ("And fufu with egusi.");
			}
			break;
			}
		}

	}

	public static void main (String [] args) {

		Scanner sc = new Scanner (System.in);

		System.out.print ("Enter a number between 1 and 12: ");
		int christmasDay = sc.nextInt();

		if (christmasDay >= 1 && christmasDay <= 12) {

			System.out.print ("On the ");
			getChristmasDays(christmasDay); 
			System.out.println (" day of Christmas, my MAGGI gave to me:");
			getMaggiChristmasMenu(christmasDay);

		}
	}

}