/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author isabe
 */
public class CuentaCorriente extends Cuenta{
    private double sobregiro; 
    
    public CuentaCorriente(String nombre, int numero, double saldo, Fecha fecha, double sobregiro){
        super(nombre, numero, saldo, fecha);
        this.sobregiro = sobregiro;
    }

    public double getSobregiro() {
        return sobregiro;
    }

    public void setSobregiro(double sobregiro) {
        this.sobregiro = sobregiro;
    }
    
    @Override 
    public boolean retirar(double valor){
        if(valor>0 && saldo + sobregiro >= valor){
            saldo -=valor;
            return true;
        }
        return false;
    }
    
    @Override
    public String mostrarDatos() {
        return super.mostrarDatos()+"\nSobregiro: $"+ sobregiro;
    }
    
}
