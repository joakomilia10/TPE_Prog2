Pasos para probar la funcionalidad del juego.

Paso 1:
ejecutar en la consola el siguiente comando:
    cd

paso 2:
ejecutar en la consola el siguiente comando:
    javac --release 8 *.java

paso 3: 
ejecutar en la consola el siguiente comando:
    java Juego ./ejemplos/ejemplo1.txt 10

en este paso 3 estamos probando el ejemplo N° 1. Hay 3 ejemplos diferentes para probar.

NOTAS:
"X" = viva
"." = muerta
"E" = enferma
"L" = latente .


Explicacion paso por paso de la implementaciond el codigo.
Existen diferentes clases las cuales tienen diferentes responsabilidades y estas se conectan para cumplir con la consigna.
Estas clases son:

1: Celda(Abstracta):
Responsabilidad: representa una celda generica del tablero.
Atributo: posicion(fila, columna).
Metodos Abstractos(obligatorios para sus clases hijas) : estaViva(), siguienteEstado()"este calcula el siguiente estado segun las reglas".

2: CeldaViva(hija de Celda):
Responsabilidad: Modela una celda viva.
Reglas:
    -Muere si tiene menos de 2 vecinos(soledad).
    -Sobrevive con 2 o 3 vecinos.
    -Muere si tiene mas de 3 vecinos (Sobrepoblacion).
Representacion grafica: "X".

3: CeldaMuerta(hija de celda):
Responsabilidad: Modela una celda muerta.
Reglas: 
    -Revive si tiene exactamente 3 vecinos vivos.
Representacion: "."

4: CeldaEnferma(hija de celda):
Responsabilidad: representar una celda enferma;
Reglas:
    -Se considera viva.
    -En la siguiente generacion muere si o si.
    -Una celda viva puede enfermarse con 25% de probabilidad.
Representacion: "F".

5: CeldaLatente(hija de celda):
Responsabilidad: Representa una celda latente.
Reglas: 
    -Se considera muerta.
    -si tiene exactamente 1 vecino vivo, se convierte en celda viva.
Representacion: "L".

6: Tablero:
Responsabilidad: Contiene la matriz de celdas y gestiona la evolucion del juego.
Metodos principales:
    -inicializarDesdeArchivo(String ruta) : carga estado incial desde archivo semilla.
    -mostrar() : imprime el tablero en consola.
    -siguienteGeneracion() : calcula y aplica la evolucion de todas las celdas.

7: Juego:
Responsabilidad: Clase principal con el main. Coordina la ejecucion del programa.
Funciones:
    -Recibe parametros (archivo semilla, nuemero de generaciones);
    -Ejecuta el ciclo de evolucion del tablero.
    -Controla intervalos entre generaciones.
