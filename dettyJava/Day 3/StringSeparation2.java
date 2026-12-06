import java.util.Arrays;

public class StringSeparation {

public static String [] Sentence(String words) {

int count = 1;

int index = 0;

int newIndex = 0;

String newWord = "";

while (index < words.length()) {

if (words.charAt(index) == 040) {

count ++;

}

index++;

}

String [] sentence = new String [count];

for (index = 0; index < words.length(); index++) {

if (words.charAt(index) == 040){

sentence [newIndex] = newWord;

newWord = "";

newIndex++;

}

else {

newWord += words.charAt(index);
}

}

sentence [newIndex] = newWord;
return sentence;
}


public static void main (String [] args){

String userInput = "I love programming";

System.out.println(Arrays.toString(Sentence(userInput));
}

}