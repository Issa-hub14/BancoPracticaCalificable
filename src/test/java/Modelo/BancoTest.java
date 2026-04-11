/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author isabe
 */
public class BancoTest {
    
    public BancoTest() {
    }
    
    private Fecha fecha = new Fecha(11, 4, 2026);
    
    @Test
    public void testExisteNumero() {
       Banco banco = new Banco(10);
       CuentaAhorros cuenta = new CuentaAhorros("Isabella", 1001, 500, fecha);
       banco.agregarCuenta(cuenta);
       
       assertTrue(banco.existeNumero(1001),"Falla en el test");
       assertFalse(banco.existeNumero(1111),"Falla en el test");
        
    }
    
    @Test
    public void testAgregarCuenta() {
        Banco banco = new Banco(10);
        CuentaAhorros cuenta = new CuentaAhorros("Isabella", 1001, 500, fecha);
        String resultado = banco.agregarCuenta(cuenta);
       
        
        assertEquals("Cuenta agregada correctamente.", resultado, "Falla en el test1");
        assertEquals(cuenta, banco.getCuentas()[0], "Falla en el test1");
    }
    
    @Test
    public void testAgregarCuentaDuplicada() {
        Banco banco = new Banco(10);
        CuentaAhorros cuenta1 = new CuentaAhorros("Isabella", 1001, 500, fecha);
        CuentaAhorros cuenta2 = new CuentaAhorros("Lucia", 1001, 300, fecha);
        banco.agregarCuenta(cuenta1);
        String resultado = banco.agregarCuenta(cuenta2);      
        
        assertEquals("Ya existe una cuenta con ese número.", resultado, "Falla en el test2");
        assertEquals(cuenta1, banco.getCuentas()[0], "Falla en el test2");
    }
    
    @Test
    public void testBuscarCuenta() {
        Banco banco = new Banco(10);
        CuentaAhorros cuenta1 = new CuentaAhorros("Isabella", 1001, 500, fecha);
        banco.agregarCuenta(cuenta1);
        Cuenta resultado = banco.buscarCuenta(1001);      
        
        assertEquals(1001, resultado.getNumero(), "Falla en el test3");
    }

    @Test
    public void testBuscarCuentaInexistente() {
        Banco banco = new Banco(10);
        Cuenta resultado = banco.buscarCuenta(111);      
        
        assertNull(resultado, "Falla en el test4");
    }
    
    @Test
    public void testMostrarDatosCuenta() {
        Banco banco = new Banco(10);
        CuentaAhorros cuenta = new CuentaAhorros("Isabella", 1001, 500, fecha);
        banco.agregarCuenta(cuenta);
        
        String resultado = banco.mostrarDatosCuenta("Isabella");
        
        
        assertTrue(resultado.contains("Número de cuenta: 1001"),"Falla en el test5");
        
    }

   
    @Test
    public void testConsignar() {
        Banco banco = new Banco(10);
        CuentaAhorros cuenta = new CuentaAhorros("Isabella", 1001, 500, fecha);
        banco.agregarCuenta(cuenta);
        
        String result = banco.consignar(1001, 200);
        assertEquals("Consignación exitosa. \nNuevo saldo: $700.0", result, "Falla en el test6");
        
    }

   
    @Test
    public void testRetirar() {
        Banco banco = new Banco(10);
        CuentaAhorros cuenta = new CuentaAhorros("Isabella", 1001, 500, fecha);
        banco.agregarCuenta(cuenta);
        
        String result = banco.retirar(1001, 200);
        assertEquals("Retiro exitoso. Nuevo saldo: $300.0", result, "Falla en el test7");
    }
    
    @Test
    public void testConsignarNocuenta() {
        Banco banco = new Banco(10);
        
        String result = banco.consignar(1001, 200);
        assertEquals("Cuenta no encontrada.", result, "Falla en el test8");
        
    }
    
     @Test
    public void testRetirarSinfondos() {
        Banco banco = new Banco(10);
        CuentaAhorros cuenta = new CuentaAhorros("Isabella", 1001, 500, fecha);
        banco.agregarCuenta(cuenta);
        
        String result = banco.retirar(1001, 700);
        assertEquals("Fondos insuficientes.", result, "Falla en el test9");
    }
}
