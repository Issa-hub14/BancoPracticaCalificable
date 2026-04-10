/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author isabe
 */
public class CuentaAhorros extends Cuenta {
    public CuentaAhorros(String nombre, int numero, double saldo, Fecha fecha){
        super(nombre, numero, saldo, fecha);
    }
    
    @Override 
    public boolean retirar(double valor){
        if(valor>0 && valor<=saldo){
            saldo -=valor;
            return true;
        }
        return false;
    }
}
