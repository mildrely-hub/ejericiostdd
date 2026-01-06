// --- 2. Codifico programa para ejercicio (Lógica) ---
const aplicarDescuento = (monto) => {
    if (typeof monto !== 'number') return null;
    
    // Si el monto es mayor a 300, aplicamos el 10%
    if (monto > 300) {
        return monto * 0.9; // Retorna el 90% del valor (descuento del 10%)
    }
    
    return monto; // Si es 300 o menos, el monto no cambia
}

// Variables para el reporte de pruebas
let passedTests = 0;
let failedTests = 0;
let totalTests = 3;

// --- 1. Codifico mi prueba ---

// Test 1: No debe aplicar descuento si el monto es 300 o menos
console.log("Test 1: No debe aplicar descuento si el monto es 300 o menos");
let result1 = aplicarDescuento(250);
if (result1 === 250) {
    console.log("Test 1: ✅ Success");
    passedTests++;
} else {
    console.log(`Test 1: ❌ Failed. Expected 250 but received ${result1}`);
    failedTests++;
}

// Test 2: Debe aplicar 10% de descuento si el monto es mayor a 300
console.log("Test 2: Debe aplicar 10% de descuento si el monto es mayor a 300");
let result2 = aplicarDescuento(500); // 10% de 500 es 50. 500 - 50 = 450
if (result2 === 450) {
    console.log("Test 2: ✅ Success");
    passedTests++;
} else {
    console.log(`Test 2: ❌ Failed. Expected 450 but received ${result2}`);
    failedTests++;
}

// Test 3: Debe retornar null si el parámetro no es un número
console.log("Test 3: Debe retornar null si el parámetro no es un número");
let result3 = aplicarDescuento("500");
if (result3 === null) {
    console.log("Test 3: ✅ Success");
    passedTests++;
} else {
    console.log(`Test 3: ❌ Failed. Expected null but received ${typeof result3}`);
    failedTests++;
}

// --- Reporte Final ---
console.log("----------------------------------------------------------");
console.log("✅ Passed Tests: " + passedTests);
console.log("❌ Failed Tests: " + failedTests);
console.log("Total Tests: " + totalTests);