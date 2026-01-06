const aplicarDescuento = (monto) => {
    if (typeof monto !== 'number') return null;
    if (monto > 300) return monto - (monto * 0.10);
    return monto;
}

let passedTests = 0;
let failedTests = 0;

console.log("Test 2: Debe aplicar 10% de descuento si el monto es mayor a 300");
let result2 = aplicarDescuento(500);

if (result2 === 450) {
    console.log("Test 2: ✅ Success");
    passedTests++;
} else {
    console.log(`Test 2: ❌ Failed. Received ${result2} but expected 450`);
    failedTests++;
}