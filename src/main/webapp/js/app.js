// Funciones compartidas de interfaz para EurekaBank Mashup
document.addEventListener('DOMContentLoaded', () => {
    const cuentaSelect = document.getElementById('cuentaOrigenRapida');
    const importeInput = document.getElementById('importe');
    const origenSelect = document.getElementById('origen');
    const destinoSelect = document.getElementById('destino');

    if (origenSelect && destinoSelect) {
        fetch('https://api.frankfurter.dev/v2/currencies')
            .then(response => {
                if (!response.ok) throw new Error('No se pudo cargar las monedas');
                return response.json();
            })
            .then(monedas => {
                const nombres = new Intl.DisplayNames(['es'], { type: 'currency' });
                const disponibles = monedas.filter(m => m.type === 'currency' && /^[A-Z]{3}$/.test(m.iso_code));
                for (const select of [origenSelect, destinoSelect]) {
                    const seleccionado = select.dataset.seleccion || select.value;
                    for (const moneda of disponibles) {
                        if ([...select.options].some(option => option.value === moneda.iso_code)) continue;
                        select.add(new Option(`${nombres.of(moneda.iso_code)} (${moneda.iso_code})`, moneda.iso_code));
                    }
                    if ([...select.options].some(option => option.value === seleccionado)) select.value = seleccionado;
                }
            })
            .catch(() => {
                const aviso = document.getElementById('monedasAviso');
                if (aviso) aviso.textContent = 'No se pudo cargar la lista completa de monedas. Inténtalo de nuevo más tarde.';
            });
    }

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
