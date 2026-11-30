package com.eurekabank.service;

import com.eurekabank.config.JpaUtil;
import com.eurekabank.model.Cuenta;
import com.eurekabank.model.Movimiento;
import com.eurekabank.repository.CuentaRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;
import java.math.BigDecimal;
import java.util.List;

/**
 * Servicio con reglas de negocio y control transaccional pesimista para cuentas bancarias.
 */
public class CuentaService {

    private final CuentaRepository cuentaRepository;

    public CuentaService() {
        this(new CuentaRepository());
    }

    public CuentaService(CuentaRepository cuentaRepository) {
        this.cuentaRepository = cuentaRepository;
    }

    public List<Cuenta> listarPorCliente(Long idCliente) {
        return cuentaRepository.listarPorCliente(idCliente);
    }

    public List<Cuenta> listarActivasPorCliente(Long idCliente) {
        return cuentaRepository.listarActivasPorCliente(idCliente);
    }

    public void depositar(Long idCuenta, BigDecimal valor) {
        depositar(idCuenta, null, valor, "Depósito bancario");
    }

    public void depositar(Long idCuenta, Long idCliente, BigDecimal valor, String descripcion) {
        ejecutarOperacion(idCuenta, idCliente, valor, true, descripcion);
    }

    public void retirar(Long idCuenta, BigDecimal valor) {
        retirar(idCuenta, null, valor, "Retiro bancario");
    }

    public void retirar(Long idCuenta, Long idCliente, BigDecimal valor, String descripcion) {
        ejecutarOperacion(idCuenta, idCliente, valor, false, descripcion);
    }

    private void ejecutarOperacion(
        Long idCuenta,
        Long idCliente,
        BigDecimal valor,
        boolean esDeposito,
        String descripcion
    ) {
        if (idCuenta == null) {
            throw new IllegalArgumentException("Cuenta inválida");
        }
        validarValor(valor);

        EntityManager em = JpaUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Cuenta cuenta = em.find(Cuenta.class, idCuenta, LockModeType.PESSIMISTIC_WRITE);
            validarCuenta(cuenta);

            if (idCliente != null && !cuenta.getCliente().getIdCliente().equals(idCliente)) {
                throw new SecurityException("La cuenta no pertenece al cliente autenticado");
            }

            BigDecimal nuevoSaldo;
            if (esDeposito) {
                nuevoSaldo = cuenta.getSaldo().add(valor);
            } else {
                if (cuenta.getSaldo().compareTo(valor) < 0) {
                    throw new IllegalArgumentException("Saldo insuficiente");
                }
                nuevoSaldo = cuenta.getSaldo().subtract(valor);
            }
            cuenta.setSaldo(nuevoSaldo);

            Movimiento movimiento = new Movimiento();
            movimiento.setCuenta(cuenta);
            movimiento.setTipo(esDeposito ? "DEPOSITO" : "RETIRO");
            movimiento.setValor(valor);
            movimiento.setDescripcion(
                (descripcion == null || descripcion.isBlank())
                    ? (esDeposito ? "Depósito bancario" : "Retiro bancario")
                    : descripcion.trim()
            );
            movimiento.setSaldoResultante(nuevoSaldo);
            em.persist(movimiento);

            em.getTransaction().commit();
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException("Error interno al procesar la operación bancaria", e);
        } finally {
            em.close();
        }
    }

    private void validarValor(BigDecimal valor) {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0 || valor.scale() > 2) {
            throw new IllegalArgumentException("El valor debe ser mayor que cero y tener máximo 2 decimales");
        }
    }

    private void validarCuenta(Cuenta cuenta) {
        if (cuenta == null) {
            throw new IllegalArgumentException("La cuenta no existe");
        }
        if (!"ACTIVA".equals(cuenta.getEstado())) {
            throw new IllegalArgumentException("La cuenta no está activa");
        }
    }
}
