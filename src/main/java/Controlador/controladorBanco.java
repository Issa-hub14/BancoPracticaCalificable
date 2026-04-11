/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

/**
 *
 * @author isabe
 */
import Modelo.Banco;
import Modelo.Cuenta;
import Modelo.CuentaAhorros;
import Modelo.CuentaCorriente;
import Modelo.Fecha;

public class controladorBanco {

    private Banco banco;

    public controladorBanco(int capacidad) {
        this.banco = new Banco(capacidad);
    }

    private boolean fechaValida(int dia, int mes, int anio) {
        if (mes < 1 || mes > 12) {
            return false;
        }
        if (dia < 1 || dia > 31) {
            return false;
        }
        if (anio < 1900 || anio > 2100) {
            return false;
        }
        return true;
    }

    public String agregarCuentaAhorros(String nombre, int numero, double saldo,
            int dia, int mes, int anio) {
        if (saldo < 0) {
            return "El saldo inicial no puede ser negativo.";
        }
        if (!fechaValida(dia, mes, anio)) {
            return "La fecha de apertura no es válida.";
        }
        Fecha fecha = new Fecha(dia, mes, anio);
        CuentaAhorros cuenta = new CuentaAhorros(nombre, numero, saldo, fecha);
        return banco.agregarCuenta(cuenta);
    }

    public String agregarCuentaCorriente(String nombre, int numero, double saldo,
            int dia, int mes, int anio, double sobregiro) {
        if (saldo < 0) {
            return "El saldo inicial no puede ser negativo.";
        }
        if (sobregiro < 0) {
            return "El sobregiro no puede ser negativo.";
        }
        if (!fechaValida(dia, mes, anio)) {
            return "La fecha de apertura no es válida.";
        }
        Fecha fecha = new Fecha(dia, mes, anio);
        CuentaCorriente cuenta = new CuentaCorriente(nombre, numero, saldo, fecha, sobregiro);
        return banco.agregarCuenta(cuenta);
    }

    public String consignar(int numero, double valor) {
        if (valor <= 0) {
            return "El valor a consignar debe ser mayor a cero.";
        }
        return banco.consignar(numero, valor);
    }

    public String retirar(int numero, double valor) {
        if (valor <= 0) {
            return "El valor a retirar debe ser mayor a cero.";
        }
        return banco.retirar(numero, valor);
    }

    public String mostrarDatosCuenta(int numero) {
        Cuenta cuentaBuscar = banco.buscarCuenta(numero);
        if (cuentaBuscar == null) {
            return "Cuenta no encontrada.";
        }
        return cuentaBuscar.mostrarDatos();
    }
    
    public String mostrarDatosCuenta(String nombre) {
        return banco.mostrarDatosCuenta(nombre);
    }

    public String consultarSaldo(int numero) {
        Cuenta cuentaBuscar = banco.buscarCuenta(numero);
        if (cuentaBuscar == null) {
            return "Cuenta no encontrada.";
        }
        return "Saldo actual: $" + cuentaBuscar.getSaldo();
    }

}
