/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package caso.pkg2;

/**
 *
 * @author elimm
 */
public class Avion {
    private String[][] asientos;
    private double cobro = 0; 
    
    public Avion(int filas, int columnas, double cobro) {
        asientos = new String[filas][columnas];
        this.cobro = cobro;
        
    }

    public int getFilas() {
        return asientos.length;
    }

    public int getColumnas() {
        return asientos[0].length;
    }

    public double getCobro() {
        return cobro;
    }

    public void setCobro(double cobro) {
        this.cobro = cobro;
    }
    

    public boolean estaOcupado(int fila, int columna) {
        return asientos[fila][columna] != null;
    }
    
    public boolean reservarAsiento(int fila, int columna) {
        if (asientos[fila][columna] == null) {
            asientos[fila][columna] = "X";
            if(fila==1){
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
            
            return true;
        }
        return false;
    }

    public boolean posicionValida(int fila, int columna) {
        if (fila < 0 || fila >= getFilas()) 
            return false;
        if (columna < 0 || columna >= getColumnas()) 
            return false;
        return true;
    }

    public String mapaAsientos() {
        String texto = "Asientos del avion para: vuelo CR-909"
                + "\nFila 1 Primera clase $500"
                + "\nFila 2 Clase Bussines $300"
                + "\nFila 3 y 4 Clase economica $100\n\n";

        texto = texto + "   ";
        for (int c = 0; c < getColumnas(); c++) {
            int num = c + 1;
            texto = texto + " " + num + "  ";
        }
        texto = texto + "\n";

        for (int f = 0; f < getFilas(); f++) {
            char letra = (char) ('A' + f);
            texto = texto + "  "+ letra + " ";


            for (int c = 0; c < getColumnas(); c++) {
                if (estaOcupado(f, c)) {
                    texto = texto + "[X] ";
                } else {
                    texto = texto + "[ ] ";
                }
                if(f==1){
                    cobro=+500;
                }
                if(f==2){
                    cobro=+300;
                }
                if(f==3){
                    cobro=+100;
                }
                if(f==4){
                    cobro=+100;
                }
                if(f==5){
                    cobro=+100;
                }
            }
            texto = texto + "\n";
        }

        return texto;
    }
}
    

