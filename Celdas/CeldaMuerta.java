package Celdas;
public class CeldaMuerta extends Celda {

    public CeldaMuerta(int fila, int columna){
        super(fila, columna);
    }

    @Override
    public boolean estaViva(){
        return false;
    }

    @Override
    public Celda siguienteEstado(int vecinosVivos){
        if(vecinosVivos == 3){
            return new CeldaViva(fila, columna);
        }
        return new CeldaMuerta(fila, columna);
    }

    @Override
    public String toString(){
        return ".";
    }
    
}
