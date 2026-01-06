const suma = (a, b) => { // Agregado parámetros (a, b) para que reciba el test

}

let passedTests = 0;
let failedTests = 0;
let totalTests = 4;

//1. La función debe retornar null sí algún parametro no es numerico
console.log(
  "Test 1: La función debe retornar null sí algún parametro no es numerico"
);

let testResult1 = suma("2", 2);

if (testResult1 === null) {
  console.log("Test 1: ✅ Success");
  passedTests++;
} else {
  console.log(
    `Test 1: ❌ Failed. Received ${typeof testResult1} but expected null`
  );
  failedTests++;
}

// Resumen final (Agregado para que salga en consola)
console.log(`Total: ${passedTests} de ${totalTests} pasados.`);