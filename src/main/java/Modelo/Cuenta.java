/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author isabe
 */
public class Cuenta {
    protected String nombre;
    protected int numero;
    protected double saldo;
    protected Fecha fecha;
    
    public Cuenta(String nombre, int numero, double saldo, Fecha fecha){
        this.nombre = nombre;
        this.numero = numero;
        this.saldo = saldo;
        this.fecha = fecha;
    }

    public String getNombre() {
        return nombre;
    }

    public int getNumero() {
        return numero;
    }

    public double getSaldo() {
        return saldo;
    }

    public Fecha getFecha() {
        return fecha;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void setFecha(Fecha fecha) {
        this.fecha = fecha;
    }
    
    public void consignacion(double valor){
        if(valor >0){
          saldo += valor;  
        } 
    }
    
    public boolean retirar(double valor){
        return false;
    }
    
    public String mostrarDatos() {
        return "Número de cuenta: " + numero +
               "\nDueño: " + nombre +
               "\nSaldo: $" + saldo +
               "\nFecha de apertura: " + fecha;
    }
}
