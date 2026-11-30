// Funciones compartidas de interfaz para EurekaBank Mashup
document.addEventListener('DOMContentLoaded', () => {
    const cuentaSelect = document.getElementById('cuentaOrigenRapida');
    const importeInput = document.getElementById('importe');
    const origenSelect = document.getElementById('origen');

    if (cuentaSelect && importeInput && origenSelect) {
        cuentaSelect.addEventListener('change', () => {
            const option = cuentaSelect.options[cuentaSelect.selectedIndex];
            const saldo = option.getAttribute('data-saldo');
            const moneda = option.getAttribute('data-moneda');
            if (saldo) {
                importeInput.value = saldo;
            }
            if (moneda) {
                origenSelect.value = moneda;
            }
        });
    }
});
