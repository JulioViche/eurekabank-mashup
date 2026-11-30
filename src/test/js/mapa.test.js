const { test } = require('node:test');
const assert = require('node:assert/strict');
const fs = require('node:fs');
const vm = require('node:vm');

test('rechaza coordenadas vacías y acepta coordenadas válidas', () => {
    const elementos = {
        latManual: { value: '' },
        lngManual: { value: '' },
        estadoUbicacion: { textContent: '' },
        estadoRutas: { textContent: '' },
        resultadosRutas: { textContent: '' }
    };
    const mapa = { setView() { return this; }, on() {}, removeLayer() {} };
    const contexto = {
        window: {},
        document: { addEventListener() {}, getElementById: (id) => elementos[id] },
        L: {
            map: () => mapa,
            tileLayer: () => ({ addTo() {} }),
            marker: () => ({ addTo() { return this; }, bindPopup() { return this; }, openPopup() {} })
        }
    };
    vm.createContext(contexto);
    vm.runInContext(fs.readFileSync('src/main/webapp/js/mapa.js', 'utf8'), contexto);

    contexto.aplicarCoordenadasManuales();
    assert.match(elementos.estadoUbicacion.textContent, /latitud entre/);
    assert.equal(elementos.latManual.value, '');

    elementos.latManual.value = '0';
    contexto.aplicarCoordenadasManuales();
    assert.match(elementos.estadoUbicacion.textContent, /latitud entre/);

    elementos.lngManual.value = '0';
    contexto.aplicarCoordenadasManuales();
    assert.match(elementos.estadoUbicacion.textContent, /ubicación manual/i);

    elementos.latManual.value = '-0.180653';
    elementos.lngManual.value = '-78.467834';
    vm.runInContext('rutasDisponibles = [{}]', contexto);
    elementos.resultadosRutas.textContent = 'Ruta anterior';
    contexto.aplicarCoordenadasManuales();
    assert.match(elementos.estadoUbicacion.textContent, /ubicación manual/i);
    assert.equal(vm.runInContext('rutasDisponibles.length', contexto), 0);
    assert.equal(elementos.resultadosRutas.textContent, '');
});
