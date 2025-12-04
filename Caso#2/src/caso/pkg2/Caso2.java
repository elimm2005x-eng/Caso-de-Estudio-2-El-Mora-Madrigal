/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package caso.pkg2;

import javax.swing.JOptionPane;

/**
 *
 * @author elimm
 */
public class Caso2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Avion asientos = new Avion(5,4,0);
        
        boolean salir = false;
        double cobro = 0;
        while (!salir) {

            String menu = 
                    "*** AEROLINEA COSTA RICA ***\n\n" +
                    "Bienvenido al sistema de la aerolinea\n" +
                    "1. Ver Mapa del Avión\n" +
                    "2. Reservar el Asiento\n" +
                    "3. Reservar el Asiento con descuento(Solo para clientes frecuentes)\n" +
                    "4. Consultar pasajero por asiento\n" +
                    "5. Ver resumen del vuelo\n" +
                    "6. Salir\n" +
                    "Seleccione una opción:";

            String opcion = JOptionPane.showInputDialog(menu);

            if (opcion == null) {
                return;
            }

            if (opcion.equals("1")) {

                String mapa = asientos.mapaAsientos();
                JOptionPane.showMessageDialog(null, mapa);

            } else if (opcion.equals("2")) {

               String entrada = JOptionPane.showInputDialog("Digite el asiento para reservar (Ej: A1, B3, C4):");

                if (entrada == null || entrada.equals("")) {
                    continue;
                }
                JOptionPane.showInputDialog("Digite el nombre del pasajero");
                JOptionPane.showInputDialog("Digite el número de pasaporte del pasajero");
                JOptionPane.showInputDialog("Digite la nacionalidad del pasajero");

                entrada = entrada.toUpperCase();

                if (entrada.length() < 2) {
                    JOptionPane.showMessageDialog(null, "Formato incorrecto.");
                    continue;
                }

                char letra = entrada.charAt(0);

                int fila = letra - 'A';

                int columna;
                try {
                    columna = Integer.parseInt(entrada.substring(1)) - 1;
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Número inválido.");
                    continue;
                }

                if (!asientos.posicionValida(fila, columna)) {
                    JOptionPane.showMessageDialog(null, "Asiento fuera de rango valido.");
                    continue;
                }

                boolean asignado = asientos.reservarAsiento(fila, columna);

                if (asignado) {
                    JOptionPane.showMessageDialog(null, "Asiento reservado correctamente.");
                    if(fila==1 && columna==1){
                        cobro=+500;
                    }
                    if(fila==2){
                        cobro=+300;
                    }
                    if(fila==3){
                        cobro=+100;
                    }
                    if(fila==4){
                        cobro=+100;
                    }
                    if(fila==5){
                        cobro=+100;
                    }
                }
                else {
                    JOptionPane.showMessageDialog(null, "Ese asiento ya está ocupado.");
                }
                

            } else if (opcion.equals("3")) {

                String entrada = JOptionPane.showInputDialog("Digite el asiento para reservar (Ej: A1, B3, C4):");

                if (entrada == null || entrada.equals("")) {
                    continue;
                }

                entrada = entrada.toUpperCase();

                if (entrada.length() < 2) {
                    JOptionPane.showMessageDialog(null, "Formato incorrecto.");
                    continue;
                }

                char letra = entrada.charAt(0);

                int fila = letra - 'A';

                int columna;
                try {
                    columna = Integer.parseInt(entrada.substring(1)) - 1;
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Número inválido.");
                    continue;
                }

                if (!asientos.posicionValida(fila, columna)) {
                    JOptionPane.showMessageDialog(null, "Asiento fuera de rango valido.");
                    continue;
                }

                boolean asignado = asientos.reservarAsiento(fila, columna);

                if (asignado) {
                    JOptionPane.showMessageDialog(null, "Asiento reservado correctamente.");
                } else {
                    JOptionPane.showMessageDialog(null, "Ese asiento ya está ocupado.");
                }
            } else if (opcion.equals("4")) {
                
            } else if (opcion.equals("5")) {
                JOptionPane.showMessageDialog(null,"La recaudacion total de todo el vuelo fue de: " + asientos.getCobro()) ;

            } else if (opcion.equals("6")) {
                salir = true;
            } else {
                JOptionPane.showMessageDialog(null, "Opción inválida.");
            }
        }
    }
}
    
    

