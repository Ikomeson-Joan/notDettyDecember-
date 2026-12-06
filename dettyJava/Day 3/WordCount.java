public class WordCount {

public static int CountingWords (String sentence) {

String word = "";

int count = 1;

int index = 0;

int newIndex = 0;

while (index < sentence.length()) {

if (sentence.charAt(index) == 040) {

count++;

}

index++;

}

String [] newWord = new String [count];

int counter = 0;
int number = 0;

for (index = 0; index < sentence.length(); index++) {

if (sentence.charAt(index) == 040) {

newWord[newIndex] = word;

newIndex++;

word = "";

}

else {

word += sentence.charAt(index);

}

}

newWord[newIndex] = word;

while (number < newWord.length) {

if (newWord[number].length() > 5) {

counter ++;

}

number ++;

}

return counter;

}

public static void main (String [] args) {

String sentence = "Arrays are homogenous and mutable";

System.out.print(CountingWords (sentence));
}

}