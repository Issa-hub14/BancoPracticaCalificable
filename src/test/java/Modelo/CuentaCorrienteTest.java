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
public class CuentaCorrienteTest {
    
    public CuentaCorrienteTest() {
    }
    private Fecha fecha= new Fecha(11, 4, 2026);
    
    @Test
    public void testGetSobregiro() {
        CuentaCorriente cuenta = new CuentaCorriente("Isabella", 1002, 500, fecha, 100);
        
        assertEquals(100, cuenta.getSobregiro(), 0.01, "Falla en el test");
       
    }

    @Test
    public void testRetirar() {
       CuentaCorriente cuenta = new CuentaCorriente("Isabella", 1002, 500, fecha, 100);
       boolean resultado = cuenta.retirar(100);
       assertTrue(resultado, "Falla en el test");
       assertEquals(400.0, cuenta.getSaldo(), "Falla en el test1");
    }
    
    @Test
    public void testRetirarSobregiro() {
       CuentaCorriente cuenta = new CuentaCorriente("Isabella", 1002, 100, fecha, 200);
       boolean resultado = cuenta.retirar(250);
       assertTrue(resultado, "Falla en el test");
       assertEquals(-150.0, cuenta.getSaldo(), 0.1, "Falla en el test2");
    }
    
    @Test
    public void testRetirarDemasiado() {
       CuentaCorriente cuenta = new CuentaCorriente("Isabella", 1002, 100, fecha, 200);
       boolean resultado = cuenta.retirar(400);
       assertFalse(resultado, "Falla en el test");
       assertEquals(100.0, cuenta.getSaldo(), 0.1, "Falla en el test3");
    }
 
    @Test
    public void testMostrarDatos() {
        CuentaCorriente cuenta = new CuentaCorriente("Isabella", 1002, 500.0, fecha, 200.0);
        String datos = cuenta.mostrarDatos();
        assertTrue(datos.contains("Sobregiro"),"Falla en el test4");
        assertTrue(datos.contains("200.0"),"Falla en el test4");
    }
    
     @Test
    public void testConsignar() {
        CuentaCorriente cuenta = new CuentaCorriente("Isabella", 1002, 500.0, fecha, 200.0);
        cuenta.consignacion(300.0);
        assertEquals(800.0, cuenta.getSaldo(), 0.01, "Falla en el test5");
    }
}
