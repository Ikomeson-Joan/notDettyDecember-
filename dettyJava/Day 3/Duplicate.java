import java.util.Arrays;

public class Duplicate {

public static int [] removeDuplicateIn(int [] numbers) {

Arrays.sort(numbers);     
int counter = 1;
int digit = numbers[0];
int [] notDuplicate = new int [numbers.length];
notDuplicate [0] = digit;

for (int index = 1; index < numbers.length; index++) {
                        
if (digit != numbers[index]) {
                
notDuplicate[counter] += numbers[index];
digit = numbers [index];
counter++;

}

}
        
int [] newArray = new int [counter]; 
int count = 0; 

while (count < counter) {

newArray[count] += notDuplicate[count];

count++;

}

return newArray;

}

public static void main(String[] args) {
        
int [] numbers = {1, 2, 2, 3, 1, 1};
        
System.out.println(Arrays.toString(removeDuplicateIn(numbers)));
    
}
}