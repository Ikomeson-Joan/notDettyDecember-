
function SecondLargestNumber (numbers) {

let largest = numbers [0]
let counter = 1
let secondLargest = 0

while (counter < numbers.length) {

if (largest <= numbers[counter]) {

secondLargest = largest
largest = numbers[counter]

}

else if (largest > numbers[counter] && secondLargest < numbers[counter]){

largest = largest
secondLargest = numbers[counter]


}

counter ++

}

return secondLargest

}


let numbers = [5, 6, 1, 4, 99, 65, 45, 4]

console.log (SecondLargestNumber (numbers))