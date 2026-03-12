package Celdas;
public abstract class Celda {
    protected int fila;
    protected int columna;

    public Celda(int fila, int columna){
        this.fila = fila;
        this.columna = columna;
    }

    public abstract boolean estaViva();
    public abstract Celda siguienteEstado(int vecinosVivos);
    
}