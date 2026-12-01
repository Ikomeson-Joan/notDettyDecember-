

function uppercase (word) {

let newWord = ""

for (let index = 0; index < word.length; index++){

if (word[index] >=  'a' && word[index] <= 'z'){

newWord += String.fromCharCode (word.charCodeAt(index)-32)
}

else{

newWord += String.fromCharCode(word.charCodeAt(index))

}

}

return newWord;

}

console.log (uppercase("the lord is good"));

