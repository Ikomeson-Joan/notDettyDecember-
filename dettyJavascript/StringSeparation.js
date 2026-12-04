
function StringSeparation (words) {

let count = 1

let index = 0

let newIndex = 0

let newWord = ""

while (index < words.length) {

if (words.charCodeAt(index) == 040) {

count ++

}

index++

}

let sentence = [count]

for (index = 0; index < words.length; index++) {

if (words.charCodeAt(index) == 32){

sentence [newIndex] = newWord

newWord = ""

newIndex++

}

else {

newWord += words.charAt(index)
}

}

sentence [newIndex] = newWord
return sentence
}



let userInput = "I love programming"

console.log (StringSeparation(userInput))