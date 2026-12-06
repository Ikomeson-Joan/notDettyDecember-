

function WordCount (sentence) {

let word = "";

let index = 0;

let newIndex = 0;

let newWord = [];

let counter = 0;
let count = 0;

for (index = 0; index < sentence.length; index++) {

if (sentence.charCodeAt(index) == 32) {

newWord[newIndex] = word;

newIndex++;

word = "";

}

else {

word += sentence.charAt(index);

}

}

newWord[newIndex] = word;

while (count < newWord.length) {

if (newWord[count].length > 5) {

counter ++;

}

count ++;

}

return counter;

}


let sentence = "Arrays are homogenous and mutable";

console.log (WordCount (sentence));