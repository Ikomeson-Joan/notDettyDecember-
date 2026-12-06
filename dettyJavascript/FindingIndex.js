
function FindingIndex (numbers) {

let counter = 0
let value = 50

while (counter < numbers.length) {

if (numbers[counter] == value) {

return counter

}

counter++

}

return -1

}


let numbers = [5, 20, 30, 99, 50, 45, 40]

console.log (FindingIndex (numbers))