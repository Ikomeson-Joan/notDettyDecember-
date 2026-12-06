import java.util.Arrays;

public class SortedArrays {

public static int [] arrays (int [] firstList, int [] secondList) {

int [] finalList = new int [firstList.length + secondList.length];

int firstListIndex = 0;
int secondListIndex = 0;
int checkingIndex = 0;

while (firstListIndex < firstList.length && secondListIndex < secondList.length) {

if (firstList [firstListIndex] < secondList [secondListIndex]) {

finalList[checkingIndex] = firstList [firstListIndex];
firstListIndex ++;

}

else {

finalList [checkingIndex] = secondList [secondListIndex];
secondListIndex ++;

}

checkingIndex ++;

}

while (firstListIndex < firstList.length) {

finalList[checkingIndex] = firstList [firstListIndex];
firstListIndex ++;
checkingIndex ++;

}

while (secondListIndex < secondList.length) {

finalList[checkingIndex] = secondList [secondListIndex];
secondListIndex ++;
checkingIndex ++;

}

return finalList;

}


public static void main (String [] args) {

int [] firstList = {1, 11, 29, 45, 103};
int [] secondList = {3, 5, 7, 9};

System.out.println (Arrays.toString (arrays (firstList, secondList)));

}
}