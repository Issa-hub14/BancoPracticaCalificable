/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Controlador;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author isabe
 */

public class controladorBancoIT {
    
    public controladorBancoIT() {
    }
    
   
    @Test
    public void testAgregarCuentaAhorros() {
        controladorBanco controlador = new controladorBanco(10);
        String resultado = controlador.agregarCuentaAhorros("Isabella", 1001, 500.0, 10, 4, 2025);
        assertEquals("Cuenta agregada correctamente.", resultado, "Fallo en el test");
    }

    
    @Test
    public void testAgregarCuentaCorriente() {
        controladorBanco controlador = new controladorBanco(10);
        String resultado = controlador.agregarCuentaCorriente("Isabella", 1001, 500.0, 10, 4, 2025, 200.0);
        assertEquals("Cuenta agregada correctamente.", resultado, "Fallo en el test1");
    }
    
    
    @Test
    public void testAgregarCuentaSaldoNegativo() {
        controladorBanco controlador = new controladorBanco(10);
        String resultado = controlador.agregarCuentaAhorros("Isabella", 1001, -500.0, 10, 4, 2025);
        assertEquals("El saldo inicial no puede ser negativo.", resultado, "Fallo en el test2");
    }
    
    @Test
    public void testAgregarCuentaSobregiroNegativo() {
        controladorBanco controlador = new controladorBanco(10);
        String resultado = controlador.agregarCuentaCorriente("Isabella", 1002, 500.0, 10, 4, 2025, -200.0);
        assertEquals("El sobregiro no puede ser negativo.", resultado,  "Fallo en el test3");
    }
    
    @Test
    public void testAgregarCuentaFechaInvalida() {
        controladorBanco controlador = new controladorBanco(10);
        String resultado = controlador.agregarCuentaAhorros("Isabella", 1001, 500.0, 31, 13, 2025);
        assertEquals("La fecha de apertura no es válida.", resultado,  "Fallo en el test4");
    }
    
    @Test
    public void testAgregarCuentaDiaInvalido() {
        controladorBanco controlador = new controladorBanco(10);
        String resultado = controlador.agregarCuentaAhorros("Isabella", 1001, 500.0, 0, 4, 2025);
        assertEquals("La fecha de apertura no es válida.", resultado,  "Fallo en el test5");
    }
    
    @Test
    public void testConsultarSaldo() {
        controladorBanco controlador = new controladorBanco(10);
        controlador.agregarCuentaAhorros("Isabella", 1001, 500.0, 10, 4, 2025);
        controlador.consignar(1001, 200.0);
        String resultado = controlador.consultarSaldo(1001);
        assertEquals("Saldo actual: $700.0", resultado,  "Fallo en el test6");
    }
    
    @Test
    public void testRetiroConSobregiro() {
        controladorBanco controlador = new controladorBanco(10);
        controlador.agregarCuentaCorriente("Isabella", 1002, 100.0, 10, 4, 2025, 200.0);
        String resultado = controlador.retirar(1002, 250.0);
        assertEquals("Retiro exitoso. Nuevo saldo: $-150.0", resultado,  "Fallo en el test7");
    }
    
    @Test
    public void testConsignarValorInvalido() {
        controladorBanco controlador = new controladorBanco(10);
        controlador.agregarCuentaAhorros("Isabella", 1001, 500.0, 10, 4, 2025);
        String resultado = controlador.consignar(1001, -100.0);
        assertEquals("El valor a consignar debe ser mayor a cero.", resultado,  "Fallo en el test8");
    }
    
    
    @Test
    public void testConsignar() {
        controladorBanco controlador = new controladorBanco(10);
        controlador.agregarCuentaAhorros("Isabella", 1001, 500.0, 10, 4, 2025);
        String resultado = controlador.consignar(1001, 200.0);
       
        assertEquals("Consignación exitosa. \nNuevo saldo: $700.0", resultado,  "Fallo en el test9");
        
    }
    
    @Test
    public void testRetirarValorInvalido() {
        controladorBanco controlador = new controladorBanco(10);
        controlador.agregarCuentaAhorros("Isabella", 1001, 500.0, 10, 4, 2025);
        String resultado = controlador.retirar(1001, -100.0);
        assertEquals("El valor a retirar debe ser mayor a cero.", resultado,  "Fallo en el test10");
    }
    
    @Test
    public void testMostrarDatosPorNumero() {
        controladorBanco controlador = new controladorBanco(10);
        controlador.agregarCuentaAhorros("Isabella", 1001, 500.0, 10, 4, 2025);
        String resultado = controlador.mostrarDatosCuenta(1001);
        assertTrue(resultado.contains("Isabella"), "Fallo en el test11");
        assertTrue(resultado.contains("1001"),  "Fallo en el test11");
        assertTrue(resultado.contains("500.0"),  "Fallo en el test11");
    }
    
    @Test
    public void testMostrarDatosPorNombre() {
        controladorBanco controlador = new controladorBanco(10);
        controlador.agregarCuentaAhorros("Isabella", 1001, 500.0, 10, 4, 2025);
        String resultado = controlador.mostrarDatosCuenta("Isabella");
        assertTrue(resultado.contains("Isabella"), "Fallo en el test12");
        assertTrue(resultado.contains("1001"), "Fallo en el test12");
    }
    
    @Test
    public void testMostrarDatosNombreVariasCuentas() {
        controladorBanco controlador = new controladorBanco(10);
        controlador.agregarCuentaAhorros("Isabella", 1001, 500.0, 10, 4, 2025);
        controlador.agregarCuentaAhorros("Isabella", 1002, 300.0, 10, 4, 2025);
        String resultado = controlador.mostrarDatosCuenta("Isabella");
        assertTrue(resultado.contains("Se encontraron 2 cuentas"), "Fallo en el test13");
    }
    
    @Test
    public void testCuentaNoEncontrada() {
        controladorBanco controlador = new controladorBanco(10);
        String resultado = controlador.mostrarDatosCuenta(9999);
        assertEquals("Cuenta no encontrada.", resultado,  "Fallo en el test14");
    }

    
    @Test
    public void testRetirar() {
       controladorBanco controlador = new controladorBanco(10);
       controlador.agregarCuentaAhorros("Isabella", 1001, 500.0, 10, 4, 2025);
       String resultado = controlador.retirar(1001, 100);
       assertEquals("Retiro exitoso. Nuevo saldo: $400.0", resultado, "Fallo en el test15");
    }

}
