
import java.util.*;

import Celdas.Celda;
import Celdas.CeldaEnferma;
import Celdas.CeldaLatente;
import Celdas.CeldaMuerta;
import Celdas.CeldaViva;

public class Tablero {

    private Celda[][] celdas;
    private int filas;
    private int columnas;

    public Tablero(int filas, int columnas){
        this.filas = filas;
        this.columnas = columnas;
        celdas = new Celda[filas][columnas];
    }

    public void inicializarDesdeArchivo(String ruta) throws Exception {
        Scanner sc = new Scanner(new java.io.File(ruta));
        filas = sc.nextInt();
        columnas = sc.nextInt();
        sc.nextLine();

        celdas = new Celda[filas][columnas];
        for(int i = 0 ; i<filas ; i++){
            String linea = sc.nextLine();
            for(int j = 0 ; j<columnas ; j++){
                char ch = linea.charAt(j);
                if (ch == 'X') {
                    celdas[i][j] = new CeldaViva(i, j);
                } else if (ch == 'E') {
                    celdas[i][j] = new CeldaEnferma(i, j);
                } else if (ch == 'L') {
                    celdas[i][j] = new CeldaLatente(i, j);
                } else {
                    celdas[i][j] = new CeldaMuerta(i, j);
                }
            }
        }
        sc.close();
    }

    public void mostrar(){
        for(int i = 0 ; i<filas ; i++){
            for(int j = 0 ; j<columnas ; j++){
                System.out.println(celdas[i][j].toString());
            }
            System.out.println();
        }
        System.out.println();
    }

    //calculo de siguiente generacion normal
    /*
    public void siguienteGeneracion(){
        Celda[][] nuevo = new Celda[filas][columnas];
        for(int i = 0 ; i<filas ; i++){
            for(int j = 0; j<columnas; j++){
                int vecinos = contarVecinoVivos(i, j);
                nuevo[i][j] = celdas[i][j].siguienteEstado(vecinos);
            }
        }
        celdas = nuevo;
    }
    */

    //calculo de siguiente generacion con probabilidad de enfermarse
    public void siguienteGeneracion() {
        Celda[][] nuevo = new Celda[filas][columnas];
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                int vecinos = contarVecinosVivos(i, j);

                // Calcular el próximo estado según reglas
                Celda siguiente = celdas[i][j].siguienteEstado(vecinos);

                // Aplicar probabilidad de enfermarse (25%) si es una celda viva
                siguiente = CeldaEnferma.posibleEnfermar(siguiente);

                // Guardar en la nueva matriz
                nuevo[i][j] = siguiente;
            }
        }
        celdas = nuevo;
    }
    

    public int contarVecinosVivos(int fila, int col) {
    int vivos = 0;
    for (int i = fila - 1; i <= fila + 1; i++) {
        for (int j = col - 1; j <= col + 1; j++) {
            // Saltar la celda actual
            if (i == fila && j == col) continue;

            // Verificar que no se salga de los límites
            if (i >= 0 && i < filas && j >= 0 && j < columnas) {
                if (celdas[i][j].estaViva()) {
                    vivos++;
                }
            }
        }
    }
    return vivos;
    }



    
    
}