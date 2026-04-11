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
public class FechaTest {
    
    public FechaTest() {
    }
    
    @Test
    public void testGet() {
        Fecha fecha = new Fecha(10, 4, 2026);
        assertEquals(10, fecha.getDia(), "Falla en el test");
        assertEquals(4, fecha.getMes(), "Falla en el test");
        assertEquals(2026, fecha.getAnio(), "Falla en el test");
    }
    
    @Test
    public void testSetDia() {
        Fecha fecha = new Fecha(10, 4, 2026);
        fecha.setDia(15);
        assertEquals(15, fecha.getDia(), "Falla en el test2");
    }

    @Test
    public void testSetMes() {
         Fecha fecha = new Fecha(10, 4, 2026);
        fecha.setMes(12);
        assertEquals(12, fecha.getMes(), "Falla en el test3");
    }
  
    @Test
    public void testSetAnio() {
         Fecha fecha = new Fecha(10, 4, 2026);
        fecha.setAnio(2025);
        assertEquals(2025, fecha.getAnio(), "Falla en el test4");
    }

  
    @Test
    public void testToString() {
        Fecha fecha = new Fecha(10, 4, 2025);
        assertEquals("10/4/2025", fecha.toString(), "Falla en el test5");
    }
    
}
