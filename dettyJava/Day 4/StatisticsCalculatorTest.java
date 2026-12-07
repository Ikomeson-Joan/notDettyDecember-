import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;


public class StatisticsCalculatorTest{

	@Test
	public void testThatICollectTwoPointsGradientIsGotten(){
			
			//Given
			double pointAHorizontal = 6.5;
			double pointAVertical = 4.6;
			double pointBHorizontal = 7.7;
			double pointBVertical= 8.2;

			//When
			double actualGradient = 3.0;
			double expectedGradient = StatisticsCalculator.calculateGradientOf(pointAHorizontal,pointAVertical,pointBHorizontal,pointBVertical);

			//Check
			assertEquals(expectedGradient, actualGradient, 0.1);
	}


	@Test
	public void testThatIHaveASetOfNumbersMeanIsSumDividedByCount(){
		//GIVEN
		int [] numbers = {1, 2, 3, 4, 5};
		
		//When 
		double actualMean = 3.0;
		double expectedMean = StatisticsCalculator.calculateMeanOf(numbers);

			//Check
		assertEquals(expectedMean, actualMean);
		
	}


	@Test
	public void testThatIHaveASetOfNumbersNumbersAreSortedInAscendingOrder(){
		//GIVEN
		int [] numbers = {11, 2, 31, 4, 5};
		
		//When 
		int [] sortedArray = {2, 4, 5, 11, 31};
		int [] expectedResult = StatisticsCalculator.sort(numbers);

		//Check
		assertArrayEquals(expectedResult, sortedArray);

	}


	@Test
	public void testThatIHaveASetOfNumbersWithCountAsOddMiddleNumberIsMedian(){
		//GIVEN
		int [] numbers = {11, 2, 31, 4, 5};
		
		//When 
		double actualMedian = 5.0;
		double expectedMedian = StatisticsCalculator.getMedianOf(numbers);

			//Check
		assertEquals(expectedMedian, actualMedian);

	}

	@Test
	public void testThatIHaveASetOfNumbersWithCountAsEvenMiddleNumberIsMedian(){
		//GIVEN
		int [] numbers = {11, 2, 31, 4, 5, 6};
		
		//When 
		double actualMedian = 5.5;
		double expectedMedian = StatisticsCalculator.getMedianOf(numbers);

			//Check
		assertEquals(expectedMedian, actualMedian);

	}

	@Test
	public void testThatIHaveASetOfNumbersRangeIsLargestMinusSmallest(){
		//GIVEN
		int [] numbers = {11, 2, 31, 4, 5, 6};
		
		//When 
		int actualRange = 29;
		int expectedRange = StatisticsCalculator.getRangeOf(numbers);

			//Check
		assertEquals(expectedRange, actualRange);

	}

	@Test
	public void testThatIHaveASetOfNumbersDeviationsFromMeanIsCalculated(){
		//GIVEN
		int [] numbers = {1, 2, 3, 4, 5};
		
		//When 
		double  actualMeanDeviation = 1.2;
		double expectedMeanDeviation = StatisticsCalculator.calculateMeanDeviationOf(numbers);

			//Check
		assertEquals(actualMeanDeviation, expectedMeanDeviation);

	}

	@Test
	public void testThatIHaveASetOfNumbersVarianceIsCalculated(){
		//GIVEN
		int [] numbers = {1, 2, 3, 4, 5};
		
		//When 
		double  actualVariance = 2.0;
		double expectedVariance = StatisticsCalculator.calculateVarianceOf(numbers);

			//Check
		assertEquals(actualVariance, expectedVariance);

	}

	@Test
	public void testThatIHaveASetOfNumbersStandardDeviationIsCalculated(){
		//GIVEN
		int [] numbers = {1, 2, 3, 4, 5};
		
		//When 
		double  actualStandardDeviation = 1.414;
		double expectedStandardDeviation = StatisticsCalculator.calculateStandardDeviationOf(numbers);

			//Check
		assertEquals(actualStandardDeviation, expectedStandardDeviation, 0.001);

	}
	

	@Test
	public void testThatIHaveASetOfNumbersModeIsNumberWithTheHighestOccurence(){
		//GIVEN
		int [] numbers = {1, 2, 3, 1, 1, 2, 3, 1};
		
		//When 
		int actualMode = 1;
		int expectedMode = StatisticsCalculator.calculateModeOf(numbers);

			//Check
		assertEquals(expectedMode, actualMode);

	}

	
	
	

	
}