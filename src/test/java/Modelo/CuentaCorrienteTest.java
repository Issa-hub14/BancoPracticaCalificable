/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author isabe
 */
public class CuentaCorrienteTest {
    
    public CuentaCorrienteTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of getSobregiro method, of class CuentaCorriente.
     */
    @Test
    public void testGetSobregiro() {
        System.out.println("getSobregiro");
        CuentaCorriente instance = null;
        double expResult = 0.0;
        double result = instance.getSobregiro();
        assertEquals(expResult, result, 0);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setSobregiro method, of class CuentaCorriente.
     */
    @Test
    public void testSetSobregiro() {
        System.out.println("setSobregiro");
        double sobregiro = 0.0;
        CuentaCorriente instance = null;
        instance.setSobregiro(sobregiro);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of retirar method, of class CuentaCorriente.
     */
    @Test
    public void testRetirar() {
        System.out.println("retirar");
        double valor = 0.0;
        CuentaCorriente instance = null;
        boolean expResult = false;
        boolean result = instance.retirar(valor);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of mostrarDatos method, of class CuentaCorriente.
     */
    @Test
    public void testMostrarDatos() {
        System.out.println("mostrarDatos");
        CuentaCorriente instance = null;
        String expResult = "";
        String result = instance.mostrarDatos();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
