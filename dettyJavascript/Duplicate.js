
function removeDuplicateIn(numbers) {

numbers = numbers.sort()
let digit = numbers[0]
let notDuplicate = []
notDuplicate [0] = digit

for (let index = 1; index < numbers.length; index++) {
                        
if (digit != numbers[index]) {
                
notDuplicate.push(numbers[index])
digit = numbers [index]

}

}

return notDuplicate

}
        
let numbers = [1, 2, 2, 3, 1, 1]
        
console.log (removeDuplicateIn(numbers))
    
