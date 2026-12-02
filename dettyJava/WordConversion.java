
public class WordConversion{

public static String UpperCase(String word){

char [] letters = word.toCharArray();

for(int index = 0; index < letters.length; index++){

if (letters[index] >= 'a' && letters[index] <= 'z'){

letters[index] = (char)(letters[index]-32);

}

}

return new String (letters);

}

public static void main (String[] args){

String word = "the lord is good";

System.out.println(UpperCase(word));

}

}