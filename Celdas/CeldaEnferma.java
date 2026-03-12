package Celdas;
import java.util.Random;

public class CeldaEnferma extends Celda {

    private static final Random rand = new Random();

    public CeldaEnferma(int fila, int columna) {
        super(fila, columna);
    }

    @Override
    public boolean estaViva(){
        return true;
    }

    @Override
    public Celda siguienteEstado(int vecinosVivos){
        //una celda enferma muere si o si en la siguiente generación
        return new CeldaMuerta(fila, columna);
    }

    @Override
    public String toString(){
        return "E"; // representacion en el tablero
    }

    //metodo auxiliar para que una celda viva pueda enfermarse con 25% de probabilidades
    public static Celda posibleEnfermar(Celda celda){
        if(celda instanceof CeldaViva){
            if(rand.nextDouble() < 0.25){
                return new CeldaEnferma(celda.fila, celda.columna);
            }
        }
        return celda;
    }
    
}
