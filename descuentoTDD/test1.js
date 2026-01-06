const aplicarDescuento = (monto) => {
    // Función vacía para verla fallar
}

let passedTests = 0;
let failedTests = 0;

console.log("Test 1: La función debe retornar null si el parámetro no es numérico");
let result1 = aplicarDescuento("500");

if (result1 === null) {
    console.log("Test 1: ✅ Success");
    passedTests++;
} else {
    console.log(`Test 1: ❌ Failed. Received ${typeof result1} but expected null`);
    failedTests++;
}