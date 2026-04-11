/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

/**
 *
 * @author isabe
 */

import Vista.VistaBanco;
import Controlador.controladorBanco;

public class main {
    public static void main(String[] args) {
        controladorBanco controlador = new controladorBanco(100);
        VistaBanco vista = new VistaBanco(controlador);
        vista.setVisible(true);
    }
}
