/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author isabe
 */
public class Banco {

    private Cuenta[] cuentas;
    private int contador;

    public Banco(int capacidad) {
        this.cuentas = new Cuenta[capacidad];
        this.contador = 0;
    }

    public Cuenta[] getCuentas() {
        return cuentas;
    }

    public int getContador() {
        return contador;
    }

    public boolean existeNumero(int numero) {
        for (int i = 0; i < contador; i++) {
            if (cuentas[i].getNumero() == numero) {
                return true;
            }
        }
        return false;
    }

    public String agregarCuenta(Cuenta nuevaCuenta) {
        if (existeNumero(nuevaCuenta.getNumero())) {
            return "Ya existe una cuenta con ese número.";
        }
        if (contador < cuentas.length) {
            cuentas[contador] = nuevaCuenta;
            contador++;
            return "Cuenta agregada correctamente.";
        }
        return "No se pueden agregar más cuentas.";
    }

    public Cuenta buscarCuenta(int numero) {
        for (int i = 0; i < contador; i++) {
            if (cuentas[i].getNumero() == numero) {
                return cuentas[i];
            }
        }
        return null;
    }

    public String mostrarDatosCuenta(String nombre) {
        String resultado = "";
        int encontradas = 0;
        for (int i = 0; i < contador; i++) {
            if (cuentas[i].getNombre().equalsIgnoreCase(nombre)) {
                resultado += cuentas[i].mostrarDatos() + "\n\n";
                encontradas++;
            }
        }
        if (encontradas == 0) {
            return "No se encontró una cuenta con ese nombre.";
        }
        if (encontradas > 1) {
            resultado = "Se encontraron " + encontradas + " cuentas:\n\n" + resultado;
        }
        return resultado;
    }

    public String consignar(int numero, double valor) {
        Cuenta cuentaBuscar = buscarCuenta(numero);
        if (cuentaBuscar == null) {
            return "Cuenta no encontrada.";
        }
        cuentaBuscar.consignacion(valor);
        return "Consignación exitosa. \nNuevo saldo: $" + cuentaBuscar.getSaldo();
    }

    public String retirar(int numero, double valor) {
        Cuenta cuentaBuscar = buscarCuenta(numero);
        if (cuentaBuscar == null) {
            return "Cuenta no encontrada.";
        }
        boolean esPosible = cuentaBuscar.retirar(valor);
        if (esPosible) {
            return "Retiro exitoso. Nuevo saldo: $" + cuentaBuscar.getSaldo();
        }
        return "Fondos insuficientes.";
    }
}
