package Celdas;

public class CeldaLatente extends Celda {
    public CeldaLatente(int fila, int columna) {
        super(fila, columna);
    }

    @Override
    public boolean estaViva(){
        return false; //se considera muerta
    }

    @Override
    public Celda siguienteEstado(int vecinosVivos){
        //una celda latente revive si tiene exactamente 1 vecino vivo
        if(vecinosVivos == 1) {
            return new CeldaViva(fila, columna);
        }
        return new CeldaLatente(fila, columna);
    }

    @Override
    public String toString(){
        return "L"; // representacion en el tablero
    }
}
