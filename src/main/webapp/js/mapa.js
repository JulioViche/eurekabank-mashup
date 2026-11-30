// ============================================================================
// Mashup de Geolocalizacion de Agencias y Rutas (Leaflet + OSM + OSRM)
// ============================================================================

const BASE_URL = window.EUREKA_BASE_URL || '';

const mapa = L.map('map').setView([-0.180653, -78.467834], 12);

L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
    attribution: '&copy; OpenStreetMap contributors'
}).addTo(mapa);

let ubicacionCliente = null;
let marcadorCliente = null;
let marcadorAgencia = null;
let agencias = [];
let rutasDibujadas = [];
let rutasDisponibles = [];
let rutaSeleccionada = null;
let seleccionManualEnMapa = false;
let consultaRutas = 0;

document.addEventListener('DOMContentLoaded', () => {
    cargarAgencias();
    document.getElementById('btnUbicacion').addEventListener('click', obtenerUbicacion);
    document.getElementById('btnUbicacionMapa').addEventListener('click', activarSeleccionManualEnMapa);
    document.getElementById('btnAplicarManual').addEventListener('click', aplicarCoordenadasManuales);
    document.getElementById('agencia').addEventListener('change', mostrarAgencia);
    document.getElementById('btnRutas').addEventListener('click', calcularRutas);
    document.getElementById('criterio').addEventListener('change', () => {
        if (rutasDisponibles.length > 0) {
            seleccionarMejorRuta(rutasDisponibles);
        }
    });

    mapa.on('click', (e) => {
        if (!seleccionManualEnMapa) {
            return;
        }
        seleccionManualEnMapa = false;
        establecerUbicacionCliente(e.latlng.lat, e.latlng.lng, 'Ubicación establecida manualmente en el mapa.');
    });
});

function escapeHTML(valor) {
    return String(valor ?? '').replace(/[&<>"']/g, (caracter) => ({
        '&': '&amp;',
        '<': '&lt;',
        '>': '&gt;',
        '"': '&quot;',
        "'": '&#39;'
    })[caracter]);
}

function establecerUbicacionCliente(latitud, longitud, mensaje) {
    invalidarRutas();
    ubicacionCliente = [latitud, longitud];
    document.getElementById('estadoUbicacion').textContent = mensaje;
    document.getElementById('latManual').value = latitud.toFixed(6);
    document.getElementById('lngManual').value = longitud.toFixed(6);

    if (marcadorCliente) {
        mapa.removeLayer(marcadorCliente);
    }
    marcadorCliente = L.marker(ubicacionCliente)
        .addTo(mapa)
        .bindPopup('<b>Mi ubicación actual</b>');
    marcadorCliente.openPopup();
    mapa.setView(ubicacionCliente, 14);
}

function obtenerUbicacion() {
    const estado = document.getElementById('estadoUbicacion');
    if (!navigator.geolocation) {
        estado.textContent = 'El navegador no soporta geolocalización. Use la ubicación manual.';
        return;
    }

    estado.textContent = 'Obteniendo ubicación actual...';
    navigator.geolocation.getCurrentPosition(
        (position) => {
            establecerUbicacionCliente(
                position.coords.latitude,
                position.coords.longitude,
                'Ubicación obtenida correctamente.'
            );
        },
        (error) => {
            let mensaje;
            switch (error.code) {
                case error.PERMISSION_DENIED:
                    mensaje = 'No se autorizó la ubicación. Puede indicar un punto en el mapa o ingresar coordenadas.';
                    break;
                case error.POSITION_UNAVAILABLE:
                    mensaje = 'No se pudo determinar la ubicación. Use la selección manual.';
                    break;
                case error.TIMEOUT:
                    mensaje = 'Tiempo agotado al obtener ubicación. Use la selección manual.';
                    break;
                default:
                    mensaje = 'Error de geolocalización. Use la selección manual.';
            }
            estado.textContent = mensaje;
        },
        {
            enableHighAccuracy: true,
            timeout: 15000,
            maximumAge: 0
        }
    );
}

function activarSeleccionManualEnMapa() {
    seleccionManualEnMapa = true;
    document.getElementById('estadoUbicacion').textContent =
        'Haga clic sobre el mapa para fijar su ubicación actual.';
}

function aplicarCoordenadasManuales() {
    const latRaw = document.getElementById('latManual').value.trim();
    const lngRaw = document.getElementById('lngManual').value.trim();
    const lat = Number(latRaw);
    const lng = Number(lngRaw);
    if (!latRaw || !lngRaw || !Number.isFinite(lat) || !Number.isFinite(lng) || lat < -90 || lat > 90 || lng < -180 || lng > 180) {
        alert('Ingrese coordenadas geográficas válidas.');
        return;
    }
    establecerUbicacionCliente(lat, lng, 'Ubicación manual aplicada correctamente.');
}

async function cargarAgencias() {
    try {
        const respuesta = await fetch(`${BASE_URL}/api/agencias`);
        if (!respuesta.ok) {
            throw new Error('Error al consultar agencias');
        }
        agencias = await respuesta.json();

        const combo = document.getElementById('agencia');
        agencias.forEach((a) => {
            const opcion = document.createElement('option');
            opcion.value = a.idAgencia;
            opcion.textContent = `${a.nombre} - ${a.ciudad}`;
            combo.appendChild(opcion);

            const marcador = L.marker([Number(a.latitud), Number(a.longitud)]).addTo(mapa);
            marcador.bindPopup(
                `<b>${escapeHTML(a.nombre)}</b><br>`
                + `${escapeHTML(a.direccion)}<br>`
                + `<small>${escapeHTML(a.horario || '')}</small>`
            );
            marcador.on('click', () => {
                combo.value = String(a.idAgencia);
                mostrarAgencia();
            });
        });
    } catch (error) {
        console.error(error);
        document.getElementById('estadoUbicacion').textContent =
            'No fue posible cargar las agencias desde el servidor.';
    }
}

function mostrarAgencia() {
    invalidarRutas();
    const id = document.getElementById('agencia').value;
    const agencia = agencias.find((a) => String(a.idAgencia) === id);
    const datosEl = document.getElementById('datosAgencia');

    if (!agencia) {
        datosEl.textContent = '';
        return;
    }

    const posicion = [Number(agencia.latitud), Number(agencia.longitud)];
    if (marcadorAgencia) {
        mapa.removeLayer(marcadorAgencia);
    }
    marcadorAgencia = L.marker(posicion)
        .addTo(mapa)
        .bindPopup(`<b>${escapeHTML(agencia.nombre)}</b>`);
    marcadorAgencia.openPopup();

    datosEl.textContent =
        `${agencia.nombre}\n`
        + `${agencia.direccion} (${agencia.ciudad}, ${agencia.provincia})\n`
        + `Teléfono: ${agencia.telefono || 'No disponible'}\n`
        + `Horario: ${agencia.horario || 'No disponible'}\n`
        + `Servicios: ${agencia.servicios || 'No disponibles'}`;

    mapa.setView(posicion, 14);
}

async function calcularRutas() {
    if (!ubicacionCliente) {
        alert('Primero obtenga su ubicación actual o márquela manualmente en el mapa.');
        return;
    }
    const id = document.getElementById('agencia').value;
    const agencia = agencias.find((a) => String(a.idAgencia) === id);
    if (!agencia) {
        alert('Seleccione una agencia bancaria.');
        return;
    }

    const origen = ubicacionCliente;
    const destino = [Number(agencia.latitud), Number(agencia.longitud)];
    const coordenadas = `${origen[1]},${origen[0]};${destino[1]},${destino[0]}`;
    const url = `https://router.project-osrm.org/route/v1/driving/${coordenadas}`
        + `?alternatives=true&overview=full&geometries=geojson&steps=true`;

    const contenedor = document.getElementById('resultadosRutas');
    invalidarRutas();
    const consulta = consultaRutas;
    try {
        contenedor.textContent = 'Calculando rutas con OSRM...';
        const respuesta = await fetch(url);
        if (!respuesta.ok) {
            throw new Error('Error de comunicación con OSRM');
        }
        const datos = await respuesta.json();
        if (datos.code !== 'Ok' || !datos.routes || datos.routes.length === 0) {
            throw new Error('No se encontraron rutas disponibles.');
        }
        if (consulta === consultaRutas) mostrarRutas(datos.routes);
    } catch (error) {
        if (consulta !== consultaRutas) return;
        console.error(error);
        contenedor.textContent = 'No fue posible calcular las rutas en este momento. Intente nuevamente.';
    }
}

function mostrarRutas(rutas) {
    limpiarRutas();
    rutasDisponibles = rutas;

    const contenedor = document.getElementById('resultadosRutas');
    contenedor.replaceChildren();
    rutaSeleccionada = null;

    rutas.forEach((ruta, indice) => {
        const distanciaKm = ruta.distance / 1000;
        const minutos = ruta.duration / 60;

        const tarjeta = document.createElement('div');
        tarjeta.className = 'ruta';
        tarjeta.dataset.indice = String(indice);

        const titulo = document.createElement('h4');
        titulo.textContent = `Ruta alternativa ${indice + 1}`;

        const distancia = document.createElement('p');
        distancia.textContent = `Distancia: ${distanciaKm.toFixed(2)} km`;

        const tiempo = document.createElement('p');
        tiempo.textContent = `Tiempo estimado: ${minutos.toFixed(0)} minutos`;

        const boton = document.createElement('button');
        boton.type = 'button';
        boton.textContent = 'Seleccionar esta ruta';
        boton.addEventListener('click', () => seleccionarRuta(indice, rutas));

        tarjeta.append(titulo, distancia, tiempo, boton);
        contenedor.appendChild(tarjeta);
    });

    seleccionarMejorRuta(rutas);
}

function seleccionarMejorRuta(rutas) {
    const criterio = document.getElementById('criterio').value;
    let indiceMejor = 0;

    if (criterio === 'equilibrada') {
        const maxDist = Math.max(...rutas.map((r) => r.distance), 1);
        const maxDur = Math.max(...rutas.map((r) => r.duration), 1);
        let mejorScore = Number.POSITIVE_INFINITY;
        rutas.forEach((ruta, indice) => {
            const score = (ruta.distance / maxDist) * 0.5 + (ruta.duration / maxDur) * 0.5;
            if (score < mejorScore) {
                mejorScore = score;
                indiceMejor = indice;
            }
        });
    } else {
        rutas.forEach((ruta, indice) => {
            const valorActual = criterio === 'tiempo' ? ruta.duration : ruta.distance;
            const valorMejor = criterio === 'tiempo' ? rutas[indiceMejor].duration : rutas[indiceMejor].distance;
            if (valorActual < valorMejor) {
                indiceMejor = indice;
            }
        });
    }

    seleccionarRuta(indiceMejor, rutas);
}

function seleccionarRuta(indice, rutas) {
    limpiarRutas();
    rutaSeleccionada = rutas[indice];

    document.querySelectorAll('#resultadosRutas .ruta').forEach((el) => {
        el.classList.toggle('activa', el.dataset.indice === String(indice));
    });

    const linea = L.geoJSON(rutaSeleccionada.geometry, {
        style: {
            color: '#0066cc',
            weight: 6,
            opacity: 0.85
        }
    }).addTo(mapa);
    rutasDibujadas.push(linea);
    mapa.fitBounds(linea.getBounds(), { padding: [30, 30] });

    const distancia = (rutaSeleccionada.distance / 1000).toFixed(2);
    const tiempo = (rutaSeleccionada.duration / 60).toFixed(0);
    document.getElementById('estadoUbicacion').textContent =
        `Ruta ${indice + 1} seleccionada: ${distancia} km, ${tiempo} minutos aproximadamente.`;

    mostrarInstrucciones(rutaSeleccionada);
}

function mostrarInstrucciones(ruta) {
    const contenedor = document.getElementById('resultadosRutas');
    const previo = contenedor.querySelector('.instrucciones');
    if (previo) {
        previo.remove();
    }
    if (!ruta.legs || ruta.legs.length === 0) {
        return;
    }

    const instrucciones = document.createElement('details');
    instrucciones.className = 'instrucciones';
    instrucciones.open = previo?.open ?? false;

    const titulo = document.createElement('summary');
    titulo.textContent = 'Instrucciones del recorrido';
    instrucciones.appendChild(titulo);

    ruta.legs.forEach((tramo, indice) => {
        if (ruta.legs.length > 1) {
            const subtitulo = document.createElement('h5');
            subtitulo.textContent = `Tramo ${indice + 1}`;
            instrucciones.appendChild(subtitulo);
        }

        const lista = document.createElement('ol');
        tramo.steps.forEach((paso) => {
            const fila = document.createElement('li');
            fila.textContent = describirManiobra(paso);
            if (paso.distance > 0 && paso.maneuver?.type !== 'arrive') {
                fila.textContent += ' ';
                const distancia = document.createElement('span');
                distancia.className = 'distancia-paso';
                distancia.textContent = paso.distance < 1000
                    ? `${Math.max(1, Math.round(paso.distance))} m`
                    : `${(paso.distance / 1000).toLocaleString('es-EC', { maximumFractionDigits: 2 })} km`;
                fila.appendChild(distancia);
            }
            lista.appendChild(fila);
        });
        instrucciones.appendChild(lista);
    });

    contenedor.appendChild(instrucciones);
}

function describirManiobra({ maneuver: maniobra, name }) {
    const { type, modifier, exit } = maniobra ?? {};
    const via = name?.trim();
    const porVia = ` por ${via || 'la vía'}`;
    const haciaVia = via ? ` hacia ${via}` : '';
    const lado = modifier?.endsWith('left') ? ' a la izquierda'
        : modifier?.endsWith('right') ? ' a la derecha' : '';
    const giro = modifier === 'uturn' ? 'Da la vuelta en U'
        : modifier === 'straight' ? 'Sigue recto'
        : modifier?.startsWith('slight ') ? `Gira ligeramente${lado}`
        : modifier?.startsWith('sharp ') ? `Haz un giro cerrado${lado}`
        : `Gira${lado}`;

    switch (type) {
        case 'depart': return `Inicia el recorrido${porVia}`;
        case 'arrive': return `Llegaste a tu destino${via ? ` en ${via}` : ''}`;
        case 'new name': return `Sigue${porVia}`;
        case 'continue': return lado || modifier === 'uturn' ? `${giro}${porVia}` : `Sigue${porVia}`;
        case 'merge': return `Incorpórate${lado} a ${via || 'la vía'}`;
        case 'ramp':
        case 'on ramp': return `Toma la rampa de entrada${lado}${haciaVia}`;
        case 'off ramp': return `Toma la salida${lado}${haciaVia}`;
        case 'fork': return `En la bifurcación, ${lado ? `mantente${lado}` : 'sigue por el ramal de frente'}${haciaVia}`;
        case 'roundabout':
        case 'rotary': return exit ? `En la rotonda, toma la salida ${exit}${haciaVia}` : `Entra en la rotonda${haciaVia}`;
        case 'exit roundabout':
        case 'exit rotary': return `Sal de la rotonda${haciaVia}`;
        case 'roundabout turn': return `En la rotonda, ${giro.toLowerCase()}${haciaVia}`;
        case 'notification':
        case 'use lane':
        case undefined: return `Sigue${porVia}`;
        default: return `${giro}${haciaVia}`;
    }
}

function limpiarRutas() {
    rutasDibujadas.forEach((linea) => mapa.removeLayer(linea));
    rutasDibujadas = [];
}

function invalidarRutas() {
    consultaRutas++;
    limpiarRutas();
    rutasDisponibles = [];
    rutaSeleccionada = null;
    document.getElementById('resultadosRutas').textContent = '';
}
