package Celdas;
public class CeldaViva extends Celda {

    public CeldaViva(int fila, int columna){
        super(fila, columna);
    }

    @Override
    public boolean estaViva(){
        return true;
    }

    @Override
    public Celda siguienteEstado(int vecinosVivos){
        if(vecinosVivos < 2 || vecinosVivos > 3){
            return new CeldaMuerta(fila, columna);
        }
        return new CeldaViva(fila, columna);
    }

    @Override
    public String toString(){
        return "X";
    }


    
}
