
function sortedArrays (firstList, secondList){

let finalList = []
let firstListIndex = 0;
let secondListIndex = 0;
let checkingIndex = 0;

while (firstListIndex < firstList.length && secondListIndex < secondList.length) {

if (firstList [firstListIndex] < secondList [secondListIndex]) {

finalList.push(firstList [firstListIndex]);
firstListIndex ++;

}

else {

finalList.push(secondList [secondListIndex]);
secondListIndex ++;

}

checkingIndex ++

}

while (firstListIndex < firstList.length) {

finalList.push(firstList [firstListIndex]);
firstListIndex ++;
checkingIndex ++;

}

while (secondListIndex < secondList.length) {

finalList.push(secondList [secondListIndex]);
secondListIndex ++;
checkingIndex ++;

}

return finalList;

}


let firstList = [1, 11, 29, 45, 103];
let secondList = [3, 5, 7, 9];

console.log (sortedArrays (firstList, secondList));