const { test } = require('node:test');
const assert = require('node:assert/strict');
const fs = require('node:fs');
const vm = require('node:vm');

test('rechaza coordenadas vacías y acepta coordenadas válidas', () => {
    const elementos = {
        latManual: { value: '' },
        lngManual: { value: '' },
        estadoUbicacion: { textContent: '' },
        resultadosRutas: { textContent: '' }
    };
    let mensaje;
    const mapa = { setView() { return this; }, on() {}, removeLayer() {} };
    const contexto = {
        window: {},
        document: { addEventListener() {}, getElementById: (id) => elementos[id] },
        alert: (texto) => { mensaje = texto; },
        L: {
            map: () => mapa,
            tileLayer: () => ({ addTo() {} }),
            marker: () => ({ addTo() { return this; }, bindPopup() { return this; }, openPopup() {} })
        }
    };
    vm.createContext(contexto);
    vm.runInContext(fs.readFileSync('src/main/webapp/js/mapa.js', 'utf8'), contexto);

    contexto.aplicarCoordenadasManuales();
    assert.ok(mensaje, 'debe rechazar ambos campos vacíos');
    assert.equal(elementos.latManual.value, '');

    mensaje = undefined;
    elementos.latManual.value = '0';
    contexto.aplicarCoordenadasManuales();
    assert.ok(mensaje, 'debe rechazar un campo vacío sin confundirlo con cero');

    mensaje = undefined;
    elementos.lngManual.value = '0';
    contexto.aplicarCoordenadasManuales();
    assert.equal(mensaje, undefined, 'cero es una coordenada válida');

    mensaje = undefined;
    elementos.latManual.value = '-0.180653';
    elementos.lngManual.value = '-78.467834';
    vm.runInContext('rutasDisponibles = [{}]', contexto);
    elementos.resultadosRutas.textContent = 'Ruta anterior';
    contexto.aplicarCoordenadasManuales();
    assert.equal(mensaje, undefined);
    assert.match(elementos.estadoUbicacion.textContent, /ubicación manual/i);
    assert.equal(vm.runInContext('rutasDisponibles.length', contexto), 0);
    assert.equal(elementos.resultadosRutas.textContent, '');
});
