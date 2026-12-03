function NegativeNumber(numbers) {

let negativeNumbers = 0;
let counter = 0;

for (let count = 0; count < numbers.length; count++) {

if (numbers[count] < 0) {
negativeNumbers++;
}

counter++;
}

return negativeNumbers;
}

numbers = [1, -2, 4, 5, -7, -3, 2];
console.log(NegativeNumber(numbers));
