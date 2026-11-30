package com.eurekabank;

import com.eurekabank.config.JpaUtil;
import com.eurekabank.model.Cuenta;
import com.eurekabank.model.Movimiento;
import com.eurekabank.repository.CuentaRepository;
import com.eurekabank.repository.MovimientoRepository;
import com.eurekabank.service.CuentaService;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class CuentaServiceTest {

    private TestDbHelper.SeedIds seed;
    private CuentaService cuentaService;
    private CuentaRepository cuentaRepository;
    private MovimientoRepository movimientoRepository;

    @BeforeEach
    void setUp() {
        TestDbHelper.initH2Schema();
        seed = TestDbHelper.seedBaseline();
        cuentaService = new CuentaService();
        cuentaRepository = new CuentaRepository();
        movimientoRepository = new MovimientoRepository();
    }

    @AfterEach
    void tearDown() {
        JpaUtil.close();
    }

    @Test
    void transferenciaActualizaAmbasCuentasYRechazaSaldoInsuficiente() {
        cuentaService.transferir(seed.idCuentaActiva(), seed.idCliente(), "99000012345", new BigDecimal("25.00"));
        assertEquals(new BigDecimal("2475.00"), cuentaRepository.buscarPorId(seed.idCuentaActiva()).orElseThrow().getSaldo());
        assertEquals(new BigDecimal("1025.00"), cuentaRepository.buscarPorId(seed.idCuentaComercio()).orElseThrow().getSaldo());
        assertEquals("TRANSFERENCIA_SALIDA", movimientoRepository.listarPorCuenta(seed.idCuentaActiva()).get(0).getTipo());
        assertEquals("TRANSFERENCIA_ENTRADA", movimientoRepository.listarPorCuenta(seed.idCuentaComercio()).get(0).getTipo());
        assertThrows(IllegalArgumentException.class, () -> cuentaService.transferir(seed.idCuentaActiva(), seed.idCliente(), "99000012345", new BigDecimal("5000.00")));
        assertEquals(new BigDecimal("1025.00"), cuentaRepository.buscarPorId(seed.idCuentaComercio()).orElseThrow().getSaldo());
    }

    @Test
    void depositarYRetirarActualizanSaldoYRegistranMovimientos() {
        cuentaService.depositar(seed.idCuentaActiva(), seed.idCliente(), new BigDecimal("500.00"), "Depósito prueba");
        cuentaService.retirar(seed.idCuentaActiva(), seed.idCliente(), new BigDecimal("300.00"), "Retiro prueba");

        Cuenta cuenta = cuentaRepository.buscarPorId(seed.idCuentaActiva()).orElseThrow();
        assertEquals(new BigDecimal("2700.00"), cuenta.getSaldo());

        List<Movimiento> movimientos = movimientoRepository.listarPorCuenta(seed.idCuentaActiva());
        assertEquals(2, movimientos.size());
        assertEquals("RETIRO", movimientos.get(0).getTipo());
        assertEquals("DEPOSITO", movimientos.get(1).getTipo());
    }

    @Test
    void rechazaRetiroMayorAlSaldo() {
        assertThrows(
            IllegalArgumentException.class,
            () -> cuentaService.retirar(seed.idCuentaActiva(), seed.idCliente(), new BigDecimal("5000.00"), null)
        );
    }

    @Test
    void rechazaValoresNegativosOCero() {
        assertThrows(
            IllegalArgumentException.class,
            () -> cuentaService.depositar(seed.idCuentaActiva(), new BigDecimal("-100.00"))
        );
        assertThrows(
            IllegalArgumentException.class,
            () -> cuentaService.retirar(seed.idCuentaActiva(), BigDecimal.ZERO)
        );
    }

    @Test
    void rechazaCuentaInexistenteInactivaYAjena() {
        assertThrows(
            IllegalArgumentException.class,
            () -> cuentaService.depositar(99999L, new BigDecimal("10.00"))
        );
        assertThrows(
            IllegalArgumentException.class,
            () -> cuentaService.depositar(seed.idCuentaInactiva(), new BigDecimal("10.00"))
        );
        assertThrows(
            SecurityException.class,
            () -> cuentaService.depositar(seed.idCuentaComercio(), seed.idCliente(), new BigDecimal("10.00"), null)
        );
    }
}
