
console.log ("Sum	", "Frequency");

let frequency = [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0];

for (let roll = 1; roll <= 36_000_000; roll++) {

let firstRoll = Math.floor (1 + Math.random() * 6);

let secondRoll = Math.floor (1 + Math.random() * 6);

let sum = firstRoll + secondRoll;

frequency [sum] += 1;

}

//console.log (frequency);

for (let loop = 2; loop <= 12; loop++) {

console.log  (`${loop}	 ${frequency [loop]}`);

}
