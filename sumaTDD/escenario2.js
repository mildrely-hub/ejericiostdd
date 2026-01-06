// --- Agregado para que funcione ---
const suma = (a, b) => { }
let passedTests = 0;
let failedTests = 0;

// --- Transcripción exacta de la imagen ---

//2. La función debe retornar 0 sino se pasó ningún parametro
console.log("Test 2: La función debe retornar 0 sino se pasó ningún parametro");

let testResult2 = suma();

if (testResult2 === 0) {
  console.log("Test 2: ✅ Success");
  passedTests++;
} else {
  console.log(`Test 2: ❌ Failed. Received ${testResult2} but expected 0`);
  failedTests++;
}

//3. La función debe poder realizar la suma correctamente
console.log("Test 3: La función debe poder realizar la suma correctamente");

let testResult3 = suma(1, 2);

if (testResult3 === 3) {
  console.log("Test 3: ✅ Success");
  passedTests++;
} else {
  console.log(`Test 3: ❌ Failed. Received ${testResult3} but expected 3`);
  failedTests++;
}

// --- Agregado para ver el resultado en consola ---
console.log(`Tests pasados: ${passedTests} | Fallidos: ${failedTests}`);