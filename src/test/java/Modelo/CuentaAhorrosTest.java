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
public class CuentaAhorrosTest {
    
    public CuentaAhorrosTest() {
    }
    private Fecha fecha= new Fecha(11, 4, 2026);

    @Test
    public void testRetirar() {
       CuentaAhorros cuenta = new  CuentaAhorros("Isabella", 1002, 500, fecha);
       boolean resultado = cuenta.retirar(100);
       assertTrue(resultado, "Falla en el test");
       assertEquals(400.0, cuenta.getSaldo(), "Falla en el test1");
    }
    
    @Test
    public void testRetirarDemasiado() {
        CuentaAhorros cuenta = new  CuentaAhorros("Isabella", 1002, 100, fecha);
       boolean resultado = cuenta.retirar(400);
       assertFalse(resultado, "Falla en el test");
       assertEquals(100.0, cuenta.getSaldo(), 0.1, "Falla en el test2");
    }
 
    @Test
    public void testMostrarDatos() {
         CuentaAhorros cuenta = new  CuentaAhorros("Isabella", 1002, 500.0, fecha);
        String datos = cuenta.mostrarDatos();
        assertTrue(datos.contains("Isabella"),"Falla en el test3");
        assertTrue(datos.contains("500.0"),"Falla en el test3");
    }
    
     @Test
    public void testConsignar() {
        CuentaAhorros cuenta = new  CuentaAhorros("Isabella", 1002, 500.0, fecha);
        cuenta.consignacion(300.0);
        assertEquals(800.0, cuenta.getSaldo(), 0.01, "Falla en el test4");
    }
    
    @Test
    public void testConsignacionNegativa() {
        CuentaAhorros cuenta = new CuentaAhorros("Isabella", 1001, 500.0, fecha);
        cuenta.consignacion(-100.0);
        assertEquals(500.0, cuenta.getSaldo(), 0.01, "Falla en el test5");
    }
}
