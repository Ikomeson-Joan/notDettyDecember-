public class StatisticsCalculator{

	public static double calculateGradientOf(double pointAHorizontal,double pointAVertical, double pointBHorizontal, double pointBVertical){

		return (pointBVertical - pointAVertical )/(pointBHorizontal - pointAHorizontal);

	}


	public static double calculateMeanOf(int [] numbers){

		double sum  = 0;
		int index = 0;

		while(index < numbers.length){
			sum += numbers[index];
			index++;
		}
		return sum/numbers.length;
	}


	public static int [] sort(int [] setOfNumbers){

		for(int index = 0; index < setOfNumbers.length - 1; index++){
			for(int checkingIndex = 0; checkingIndex < setOfNumbers.length - 1 - index; checkingIndex++){
				
				if (setOfNumbers[checkingIndex] > setOfNumbers[checkingIndex + 1]){
					
					setOfNumbers[checkingIndex] = setOfNumbers[checkingIndex] + setOfNumbers[checkingIndex + 1];
					setOfNumbers[checkingIndex + 1] = setOfNumbers[checkingIndex] - setOfNumbers[checkingIndex + 1];
					setOfNumbers[checkingIndex] = setOfNumbers[checkingIndex] - setOfNumbers[checkingIndex + 1];
					
				}

			}
		}

			return setOfNumbers;


	}

	private static double getMedianOfOddLength(int[] numbers){
		int [] sortedArray = sort(numbers);
		
		return sortedArray[numbers.length / 2];

	}

	private static double getMedianOfEvenLength(int[] numbers){
		int [] sortedArray = sort(numbers);

		int medianOne = sortedArray[numbers.length / 2];
		int medianTwo = sortedArray[(numbers.length / 2) - 1];
		
		return (medianOne + medianTwo) / 2.0 ;

	}
	
	public static double getMedianOf(int[] numbers){

		if (numbers.length % 2 != 0) return getMedianOfOddLength(numbers);
		return getMedianOfEvenLength(numbers);
	}

	public static int getRangeOf(int [] numbers){
		int [] sortedArray = sort(numbers);
		return sortedArray[sortedArray.length - 1] - sortedArray[0];	
	}
	
	public static double calculateMeanDeviationOf(int []numbers){
		double sum = 0;
		double mean = calculateMeanOf(numbers);
		for(int index = 0; index< numbers.length; index++){
			double deviation =  numbers[index] - mean;

			if ( deviation < 0) deviation = deviation * -1.0;

			sum += deviation ;
		}
		return sum/numbers.length;
	}

		
	public static double calculateVarianceOf(int []numbers){
		double sum = 0;
		double mean = calculateMeanOf(numbers);
		for(int index = 0; index< numbers.length; index++){
			double deviation =  numbers[index] - mean;
			sum += deviation * deviation ;
		}
		return sum/numbers.length;
	}

	
	public static double calculateStandardDeviationOf(int []numbers){
		
		return Math.sqrt (calculateVarianceOf(numbers));
	}


	public static int calculateModeOf(int [] numbers){

		int mostOccuringNumber = numbers[0];
		int mode = 0;

		for (int index = 0; index < numbers.length; index++){

			int currentMostOccuringNumber = numbers[index];
			int counter = 0;

			for (int count = 0; count < numbers.length; count++) {
				if (numbers[count] == currentMostOccuringNumber)
					counter++;

			}

			if (counter > mode) {

				mostOccuringNumber = currentMostOccuringNumber;
				mode = counter;

			}
		}
		return mostOccuringNumber;
	}


	



//Mean
//Median
//Range
//MeanDeviation
//Standard Deviation
//Variance

	

}