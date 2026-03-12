public class Juego {
    
    public static void main(String[] args) throws Exception {
        if(args.length<2){
            System.out.println("uso : java juego archivo.txt generaciones");
            return;
        }

        String archivo = args[0];
        int generaciones = Integer.parseInt(args[1]);

        Tablero tablero = new Tablero(0,0);
        tablero.inicializarDesdeArchivo(archivo);

        for(int g = 0; g<generaciones; g++){
            System.out.println("Generacion " + g + ":");
            tablero.mostrar();
            tablero.siguienteGeneracion();
            Thread.sleep(500); //medio segundo entre pasos
        }
    }

}
