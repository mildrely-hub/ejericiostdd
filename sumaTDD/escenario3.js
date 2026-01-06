// --- Agregado para que funcione de forma independiente ---
const suma = (...nums) => { } 
let passedTests = 0;
let failedTests = 0;
let totalTests = 4;

// --- Transcripción exacta de la imagen ---

// 4. La función debe poder hacer la suma de cualquier cantidad de numeros
console.log(
  "Test 4: La función debe poder hacer la suma de cualquier cantidad de numeros"
);

let testResult4 = suma(1, 2, 3, 4, 5);

if (testResult4 === 15) {
  console.log("Test 4: ✅ Success");
  passedTests++;
} else {
  console.log(`Test 4: ❌ Failed. Received ${testResult4} but expected 15`);
  failedTests++;
}

console.log("----------------------------------------------------------");
console.log("✅ Passed Tests: " + passedTests);
console.log("❌ Failed Tests: " + failedTests);
console.log("Total Tests: " + totalTests);