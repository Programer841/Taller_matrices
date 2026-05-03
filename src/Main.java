import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {
    static Scanner teclado = new Scanner(System.in);
    static Random aleatorio = new Random();
    static byte escogeMenu;

    public static void main(String[] args) {
        // ----------------- INICIO ALGORITMO---------------------------------------------------------------------------
        do{
            System.out.println("""
                    Bienvenido, porfavor digite a que ejercicios quieres acceder,
                    MATRICES (1), ARRAYS (2), para salir (3)""");
            escogeMenu = teclado.nextByte();
            switch (escogeMenu) {
                case 1: // MATRICES
                    mostrarMenu_MATRICES();
                    break;
                case 2: // ARRAYS
                    mostrarMenu_LISTAS();
                    break;
                case 3: //SALIR
                    break;
                default:
                    //Error, el usuario ingresa un ejercicio que no esta
                    System.out.println("Error, porfavor ingrese un valor que coincida con las opciones");
                    break;
            }
        }while(escogeMenu != 3);
    }




    public static void mostrarMenu_MATRICES(){
        do {
            // ----------------- PARTE #1 - MATRICES -----------------------------------------------------------------------
            System.out.println("\n Seleccione un ejercicio de *MATRICES* (1 al 10) o ingrese 11 para salir");
            escogeMenu = teclado.nextByte();
            switch (escogeMenu) {
                case 1: // Ejercicio 1
                    unoMATRIZ();
                    break;
                case 2: // Ejercicio 2
                    dosMATRIZ();
                    break;
                case 3: // Ejercicio 3
                    tresMATRIZ();
                    break;
                case 4: // Ejercicio 4
                    cuatroMATRIZ();
                    break;
                case 5: // Ejercicio 5
                    cincoMATRIZ();
                    break;
                case 6: // Ejercicio 6
                    seisMATRIZ();
                    break;
                case 7: // Ejercicio 7
                    sieteMATRIZ();
                    break;
                case 8: // Ejercicio 8
                    ochoMATRIZ();
                    break;
                case 9: // Ejercicio 9
                    nueveMATRIZ();
                    break;
                case 10: // Ejercicio 10
                    diezMATRIZ();
                    break;
                case 11: // Salir
                    break;
                default:
                    //Error, el usuario ingresa un ejercicio que no esta
                    System.out.println("Error, porfavor ingrese un valor que coincida con las opciones");
                    break;
            }
        } while (escogeMenu != 11);
    }




    public static void mostrarMenu_LISTAS(){
        do {
            // ----------------- PARTE #2 - LISTAS -------------------------------------------------------------------------
            System.out.println("\nSeleccione un ejercicio de *LISTAS* (1 al 9) o ingrese 10 para salir");
            escogeMenu = teclado.nextByte();
            switch (escogeMenu) {
                case 1: // Ejercicio 1
                    uno_LISTAS();
                    break;
                case 2: // Ejercicio 2
                    dos_LISTAS();
                    break;
                case 3: // Ejercicio 3
                    tres_LISTAS();
                    break;
                case 4: // Ejercicio 4
                    cuatro_LISTAS();
                    break;
                case 5: // Ejercicio 5
                    cinco_LISTAS();
                    break;
                case 6: // Ejercicio 6
                    seis_LISTAS();
                    break;
                case 7: // Ejercicio 7
                    siete_LISTAS();
                    break;
                case 8: // Ejercicio 8
                    ocho_LISTAS();
                    break;
                case 9: // Ejercicio 9
                    nueve_LISTAS();
                    break;
                case 10: // Salir
                    break;
                default:
                    //Error, el usuario ingresa un ejercicio que no esta
                    System.out.println("Error, porfavor ingrese un valor que coincida con las opciones");
                    break;
            }
        } while (escogeMenu != 10);
    }



    // ___________________________________ COMIENZO DE LOS EJERCICIOS DE MATRICES ___________________________________________





    public static void unoMATRIZ() {
        // ************************************************************************************************************
        System.out.println("1. Crear una matriz de 3x3, llenarla con números ingresados por el usuario y mostrarla\n" +
                "en pantalla.");
        // ************************************************************************************************************

        int[][] matriz = new int[3][3];

        // Da valores a cada posicion de la matriz
        for (int f = 0; f < matriz.length; f++) {
            for (int c = 0; c < matriz[f].length; c++) {
                System.out.println("Porfavor ingrese el valor de la matriz en la poscion [" + f + "][" + c + "]");
                matriz[f][c] = teclado.nextInt();
            }
        }
        // Imprime valroes
        System.out.println("Estos fueron los valores de la matriz");
        for (int f = 0; f < matriz.length; f++) {
            for (int c = 0; c < matriz[f].length; c++) {
                System.out.print(matriz[f][c] + " ");
            }
            System.out.println("");
        }
    }
    // ---------------------------------------------------------------------------------------------------------------------------------


    public static void dosMATRIZ() {
        // ************************************************************************************************************
        System.out.println("2. Calcular la suma de todos los elementos de una matriz de 3x3");
        // ************************************************************************************************************

        int[][] matriz = new int[3][3];
        int suma = 0;

        // Asigna valores aleatorios a cada posicion de la matriz, con numeros del 1 al 9
        for (int f = 0; f < matriz.length; f++) {
            for (int c = 0; c < matriz[f].length; c++) {
                matriz[f][c] = aleatorio.nextInt(9) + 1;
            }
        }

        // Imprime valores
        System.out.println("Estos fueron los valores de la matriz");
        for (int f = 0; f < matriz.length; f++) {
            for (int c = 0; c < matriz[f].length; c++) {
                System.out.print(matriz[f][c] + " ");
            }
            System.out.println("");
        }

        // Suma los valores
        for (int f = 0; f < matriz.length; f++) {
            for (int c = 0; c < matriz[f].length; c++) {
                suma += matriz[f][c];
            }
        }
    /** hoola
    * */
        System.out.println("La suma de los valores de la matriz 3x3 es de: " + suma + " unidades");
    }
    // ---------------------------------------------------------------------------------------------------------------------------------


    public static void tresMATRIZ() {
        // ************************************************************************************************************
        System.out.println("3. Mostrar el número mayor y el menor dentro de una matriz");
        // ************************************************************************************************************

        int[][] matriz = new int[2][2];
        int nMayor = 0;
        int[] posicion_nMayor = new int[2]; //Guardaremos la poscion del # mayor en un vector, donde [0] = su fila y [1] = su columna
        int nMenor = 0;
        int[] posicion_nMenor = new int[2]; //Guardaremos la poscion del # menor en un vector, donde [0] = su fila y [1] = su columna

        // Asigna valores aleatorios a cada posicion de la matriz, con numeros del 1 al 9
        for (int f = 0; f < matriz.length; f++) {
            for (int c = 0; c < matriz[f].length; c++) {
                matriz[f][c] = aleatorio.nextInt(9) + 1;
            }
        }

        // Halla el valor mayor y menor de la matriz
        for (int f = 0; f < matriz.length; f++) {
            for (int c = 0; c < matriz[f].length; c++) {
                if (f == 0) {
                    nMayor = matriz[f][c];
                    nMenor = matriz[f][c];

                    // Donde [0] = su fila y [1] = su columna
                    posicion_nMayor[0] = f;
                    posicion_nMayor[1] = c;

                    posicion_nMenor[0] = f;
                    posicion_nMenor[1] = c;
                }
                if (matriz[f][c] > nMayor) {
                    nMayor = matriz[f][c];
                    posicion_nMayor[0] = f;
                    posicion_nMayor[1] = c;
                }
                if (matriz[f][c] < nMenor) {
                    nMenor = matriz[f][c];
                    posicion_nMenor[0] = f;
                    posicion_nMenor[1] = c;
                }
            }
        }

        // Imprime valores
        System.out.println("\nEstos fueron los valores de la matriz");
        for (int f = 0; f < matriz.length; f++) {
            for (int c = 0; c < matriz[f].length; c++) {
                System.out.print(matriz[f][c] + " ");
            }
            System.out.println("");
        }
        // Impirme el # mayor y menor
        System.out.println("El # MAYOR de la matriz fue: " + matriz[posicion_nMayor[0]][posicion_nMayor[1]]);
        System.out.println("El # MENOR de la matriz fue: " + matriz[posicion_nMenor[0]][posicion_nMenor[1]]);
    }
    // ---------------------------------------------------------------------------------------------------------------------------------




    public static void cuatroMATRIZ(){
        // ************************************************************************
        System.out.println("4. Mostrar la suma de cada fila de una matriz.");
        // ************************************************************************

        int tamanoFila = 3;
        int [][] matriz = new int [tamanoFila][4];
        int [] suma = new int [tamanoFila];

        // Asigna valores aleatorios a cada posicion de la matriz, con numeros del 1 al 9
        for(int f = 0 ; f < matriz.length ; f++){
            for(int c = 0 ; c < matriz[f].length ; c++){
                matriz[f][c] = aleatorio.nextInt(9)+1;
            }
        }

        // Imprime valores
        System.out.println("Estos fueron los valores de la matriz");
        for(int f = 0 ; f < matriz.length ; f++){
            for(int c = 0 ; c < matriz[f].length ; c++){
                System.out.print(matriz[f][c] + " ");
            }
            System.out.println("");
        }
        // Suma los valores de cada fila de la amtriz
        for(int f = 0 ; f < tamanoFila ; f++){
            for(int c = 0 ; c < matriz[f].length ; c++){
                suma [f] += matriz[f][c];
            }
        }

        // Imprime los resutlados de la suma
        for(int f = 0 ; f < tamanoFila ; f++){
            System.out.println("La suma de la fila #"+f+" es de "+suma[f]+" unidades");
        }
    }
    // ---------------------------------------------------------------------------------------------------------------------------------




    public static void cincoMATRIZ(){
        // *****************************************************************************************
        System.out.println("5. Mostrar la suma de cada columna de una matriz.\n");
        // *****************************************************************************************

        int tamanoColumna = 4;
        int [][] matriz = new int [3][tamanoColumna];
        int [] suma = new int [tamanoColumna];

        // Asigna valores aleatorios a cada posicion de la matriz, con numeros del 1 al 9
        for(int f = 0 ; f < matriz.length ; f++){
            for(int c = 0 ; c < matriz[f].length ; c++){
                matriz[f][c] = aleatorio.nextInt(9)+1;
            }
        }

        // Imprime valores
        System.out.println("Estos fueron los valores de la matriz");
        for(int f = 0 ; f < matriz.length ; f++){
            for(int c = 0 ; c < matriz[f].length ; c++){
                System.out.print(matriz[f][c] + " ");
            }
            System.out.println("");
        }

        // Ejecuta la suma de columas
        for(int f = 0 ; f < matriz.length ; f++){
            for(int c = 0 ; c < tamanoColumna ; c++){
                suma [c] += matriz[f][c];
            }
        }

        // Imprime los resutlados de la suma
        for(int c = 0 ; c < tamanoColumna ; c++){
            System.out.println("La suma de la columna #"+c+" es de "+suma[c]+" unidades");
        }
    }
     // ---------------------------------------------------------------------------------------------------------------------------------




    public static void seisMATRIZ(){
        // ************************************************************************************************************
        System.out.println("6. Buscar un número dentro de la matriz e indicar su posición (fila y columna).");
        // ************************************************************************************************************

        int [][] matriz = { {1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int [] posicion_nBuscar = new int [2]; //Guardaremos la poscion del # a buscar en un vector, donde [0] = su fila y [1] = su columna
        int nBuscar;

        // El numero a buscar sera de una posicion aleatoria
        nBuscar = matriz[ aleatorio.nextInt(matriz.length) ][ aleatorio.nextInt(matriz[0].length) ];

        // Halla el numero que estamos buscando
        for(int f = 0 ; f < matriz.length ; f++){
            for(int c = 0 ; c < matriz[f].length ; c++){
                if (matriz[f][c] == nBuscar){
                    posicion_nBuscar [0] = f ;
                    posicion_nBuscar [1] = c ;
                }
            }
        }

        // Imprime valores de la matriz
        System.out.println("\nEstos fueron los valores de la matriz");
        for(int f = 0 ; f < matriz.length ; f++){
            for(int c = 0 ; c < matriz[f].length ; c++){
                System.out.print(matriz[f][c] + " ");
            }
            System.out.println("");
        }
        // Impirme en que posicion se encontro en numero buscado
        System.out.println("El # BUSCADO de la matriz fue: "+nBuscar );
        System.out.println("Y su posicion en la matriz, es: ["+posicion_nBuscar[0]+"]["+posicion_nBuscar[1]+"]");
    }
    // ---------------------------------------------------------------------------------------------------------------------------------




    public static void sieteMATRIZ(){
        // ******************************************************************************************
        System.out.println("7. Mostrar la diagonal principal y la diagonal secundaria.\n");
        // ******************************************************************************************

        // El tamaño de la matriz es aleatoria, pero siempre genera una matriz cuadrada
        int tamanoFila = aleatorio.nextInt(5)+2;
        int tamanoColumna = tamanoFila;
        int [][] matriz = new int[tamanoFila][tamanoColumna];

        // Asigna valores aleatorios a cada posicion de la matriz, con numeros del 1 al 9
        for(int f = 0 ; f < matriz.length ; f++){
            for(int c = 0 ; c < matriz[f].length ; c++){
                matriz[f][c] = aleatorio.nextInt(9)+1;
            }
        }

        // Imprime los valores de la matriz en diagonal
        System.out.println("Estos son los valores de la matriz original");
        for (int f = 0 ; f < matriz.length ; f++){
            for (int c = 0 ; c < matriz[f].length ; c++){
                System.out.print(matriz[f][c]+" ");
            }
            System.out.println("");
        }

        // Imprime los valores que forman la diagonal principal y secundaria de la matriz
        System.out.println("Estos son los valores que conforman las diagonales de la matriz\n");
        for (int f = 0; f < tamanoFila; f++) {
            for (int c = 0; c < tamanoFila; c++) {
                if (f == c){
                    System.out.print(matriz[f][c] + " ");
                }
                else if( (f + c) == (tamanoFila - 1) ){
                    System.out.print(matriz[f][c] + " ");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println("");
        }
    }
    // ---------------------------------------------------------------------------------------------------------------------------------




    public static void ochoMATRIZ(){
        // ***************************************************************************************
        System.out.println("8. Transponer una matriz (intercambiar filas por columnas).");
        // ***************************************************************************************

        int [][] matriz = { {1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int [][] matrizTranspuesta = new int [matriz.length][matriz[0].length];

        // Imprime valores de la matriz
        System.out.println("\nEstos fueron los valores de la matriz");
        for(int f = 0 ; f < matriz.length ; f++){
            for(int c = 0 ; c < matriz[f].length ; c++){
                System.out.print(matriz[f][c] + " ");
            }
            System.out.println("");
        }

        // Transponer la matriz
        for(int f = 0 ; f < matriz.length ; f++){
            for(int c = 0 ; c < matriz[f].length ; c++){
                // invertimos [f][c] por [c][f] en el arreglo matriz
                matrizTranspuesta[c][f] = matriz[f][c];
            }
        }

        // Imprime a la matriz transpuesta
        System.out.println("Esta es la matriz transpuesta");
        for(int f = 0 ; f < matriz.length ; f++){
            for(int c = 0 ; c < matriz[f].length ; c++){
                System.out.print(matrizTranspuesta[f][c] + " ");
            }
            System.out.println("");
        }
    }
    // ---------------------------------------------------------------------------------------------------------------------------------




    public static void nueveMATRIZ(){
        // ********************************************************************
        System.out.println("9. Multiplicar dos matrices 3x3.\n");
        // ********************************************************************

        int A_tamFila = 3, A_tamColumna = 3;
        int B_tamFila = 3, B_tamColumna = 3;
        int [][] A_matriz = new int[A_tamFila][A_tamColumna];
        int [][] B_matriz = new int[B_tamFila][B_tamColumna];
        int [][] resultado = new int[A_tamFila][B_tamColumna];
        int sumador;

        // _________ ASIGNA VALORES ALEATORIOS A LAS POSCIONES DE LAS MATRICES _________________________________________
        // Asigna al arreglo A_matriz, del 0 al 9
        for(int f = 0 ; f < A_tamFila ; f++){
            for(int c = 0 ; c < A_tamColumna ; c++){
                A_matriz[f][c] = aleatorio.nextInt(9);
            }
        }
        // Asigna al arreglo B_matriz, del 0 al 9
        for(int f = 0 ; f < B_tamFila ; f++){
            for(int c = 0 ; c < B_tamColumna ; c++){
                B_matriz[f][c] = aleatorio.nextInt(9);
            }
        }

        // _________ IMPRIME AMBAS MATRICES ____________________________________________________________________________
        // Imprime la matriz A
        System.out.println("Estos son los valores de la matriz A");
        for(int f = 0 ; f < A_tamColumna ; f++){
            for(int c = 0 ; c < A_tamColumna ; c++){
                System.out.print(A_matriz[f][c]+" ");
            }
            System.out.println("");
        }
        // Imprime la matriz B
        System.out.println("\nEstos son los valores de la matriz B");
        for(int f = 0 ; f < B_tamFila ; f++){
            for(int c = 0 ; c < B_tamColumna ; c++){
                System.out.print(B_matriz[f][c]+" ");
            }
            System.out.println("");
        }
        System.out.println("");

        // __________ MULTIPLICA LAS MATRICES __________________________________________________________________________

        // Ejecuta la multiplicacion solo si el tamano de la columa de A y la fila de B, son iguales
        if (A_tamColumna == B_tamFila) {
            // Multiplica las matrices
            for (int filaA = 0; filaA < A_tamFila; filaA++) {
                for (int colB = 0; colB < B_tamColumna; colB++) {
                    sumador = 0;
                    for (int k = 0; k < A_tamColumna; k++) {
                        // Multiplica la matriz A por la transpuesta de B, el resultado lo va sumando
                        sumador += (A_matriz[filaA][k] * B_matriz[k][colB]);
                    }
                    resultado[filaA][colB] = sumador;
                }
            }
        }
        else{
            System.out.println("Error, las matrices no se pueden multiplicar");
        }
        // ______________ IMPRIME EL RESULTADO DE LA MULTIPLICACION ____________________________________________________

        System.out.println("Esta es la matriz resultante");
        for(int f = 0 ; f < B_matriz.length ; f++){
            for(int c = 0 ; c < B_matriz[f].length ; c++){
                System.out.print(resultado[f][c]+" ");
            }
            System.out.println("");
        }

    }
    // ---------------------------------------------------------------------------------------------------------------------------------




    public static void diezMATRIZ(){
        // *******************************************************************************************************************
        System.out.println("10. Crear un sistema de notas usando una matriz (filas = estudiantes, columnas = notas)\n" +
                        "y calcular el promedio por estudiante.\n");
        // *******************************************************************************************************************

        byte cantEstudiantes = 3;
        byte cantNotas = 3;
        double [][] notas = new double [cantEstudiantes][cantNotas];
        double [] sumaNotas = new double[cantEstudiantes];
        double [] promedios = new double[cantEstudiantes];

        // Asigna una nota aleatoria en cada poscion de la matriz, del 0 al 5
        for(int f = 0 ; f < cantEstudiantes ; f++){
            for(int c = 0 ; c < cantNotas ; c++){
                notas[f][c] = aleatorio.nextInt(51) / 10.0;
            }
        }

        // Halla el promedio de cada estudiante
        for(int f = 0 ; f < cantEstudiantes ; f++){
            for(int c = 0 ; c < cantNotas ; c++){
                sumaNotas[f] += notas[f][c];
            }
            promedios[f] = (sumaNotas[f] / cantEstudiantes);
        }


        //Imprime la matriz de notas
        System.out.println("Estas son las notas de los estudiantes(Filas) x notas(Columnas)");
        for(int f = 0 ; f < cantEstudiantes ; f++){
            for(int c = 0 ; c < cantNotas ; c++){
                System.out.print(notas[f][c]+" ");
            }
            System.out.println("");
        }

        // Imprime el promedio por estudiante
        for(int f = 0 ; f < cantEstudiantes ; f++){
            System.out.println("El estudiante #"+(f+1)+" saco un promedio de "+promedios[f]);
        }
    }
    // ---------------------------------------------------------------------------------------------------------------------------------




    // ___________________________________ COMIENZO DE LOS EJERCICIOS DE LISTAS ___________________________________________





    public static void uno_LISTAS(){
        System.out.println("1. Crear un ArrayList de enteros, agregar 50 números aleatorios entre (1-50) y mostrarlos.\n");

        ArrayList<Integer> lista = new ArrayList<>();

        // Agregar 50 números aleatorios entre (1-50) a la lista
        for (int i = 0 ; i < 50 ; i++){
            lista.add( aleatorio.nextInt(50)+1 );
        }

        // Imprime la lista
        System.out.println("Esta es la lista de numeros: "+lista);
    }




    public static void dos_LISTAS(){
        System.out.println("2. Calcular la suma de los elementos de la lista.\n");

        ArrayList<Integer> lista = new ArrayList<>();
        int suma = 0;

        // Agregar 50 números aleatorios entre (1-50) a la lista
        for(int i = 0 ; i < 50 ; i++){
            lista.add( aleatorio.nextInt(50)+1 );
        }

        // Hace la suma de los numero de la lista
        for(int i = 0 ; i < lista.size() ; i++){
            suma += lista.get(i);
        }

        // Imprime la lista
        System.out.println("Esta es la lista de numeros: "+lista);

        //Imprime el resultado de la suma
        System.out.println("El resultado de la suma es de "+suma);
    }




    public static void tres_LISTAS(){
        System.out.println("3. Mostrar el número mayor de la lista.\n");

        ArrayList<Integer> lista = new ArrayList<>();
        int nMayor;

        // Agregar 50 números aleatorios entre (1-50) a la lista
        for(int i = 0 ; i < 50 ; i++){
            lista.add( aleatorio.nextInt(50)+1 );
        }

        // Halla el numero mayor de la lista
        nMayor = lista.get(0); // Antes de empezar a comparar, ponemos como mayor el primer numero
        for(int i = 0 ; i < lista.size() ; i++){
            if (lista.get(i) > nMayor){
                nMayor = lista.get(i);
            }
        }

        // Imprime la lista
        System.out.println("Esta es la lista de numeros: "+lista);

        //Imprime el numero mayor
        System.out.println("El numero mayor entre la lista es "+ nMayor);
    }




    public static void cuatro_LISTAS(){
        System.out.println("4. Buscar un número en la lista e indicar si existe.\n");

        ArrayList<Integer> lista = new ArrayList<>();
        int nBuscar;
        int posicion_nBuscar = -1; // -1 porque no hemos buscado aun
        boolean errorNumeroFueraRango;
        boolean existeNumeroLista = false;

        // Agregar 50 números aleatorios entre (1-50) a la lista
        for(int i = 0 ; i < 50 ; i++){
            lista.add( aleatorio.nextInt(50)+1 );
        }

        // Imprime la lista
        System.out.println("Esta es la lista de numeros: "+lista);

        // Pregunta al usuario a el numero a buscar, y evalua si esta entre 1 y 50
        do {
            errorNumeroFueraRango = false; // reinicia este valor para volver a evaluarlo ams tarde, dado el caso
            System.out.println("Usuario, que numero desea buscar de en la lista, del 1 al 50?");
            nBuscar = teclado.nextInt();
            if(nBuscar < 1 || nBuscar > 50){
                System.out.println("Error, el numero ingresado esta fuera de rango, intentalo de nuevo");
                errorNumeroFueraRango = true;
            }
        } while (errorNumeroFueraRango == true);
        // Existen dos formas, usando metodos, o manualmente, pero no se cual de las dos evaluara el profe, supongo que el docente desea
        //  evaluar como usamos los metodos y veamos su eficiencia vs las matrices :3

        // La forma manual

        // Busca el numero
        for(int i = 0 ; i < lista.size() ; i++){
            // si lo encuentra sale del bucle, dejando de buscar
            if (lista.get(i) == nBuscar){
                existeNumeroLista = true;
                posicion_nBuscar = i;
                break;
            }
            // si a ultimas no encontro nada, existeNumeroLista, sera falso
        }

        //Imprime si existe o no el numero mayor, e idica su posicion
        if(existeNumeroLista){
            System.out.println("El numero "+nBuscar+" SI se encuentra en la lista, y esta en la poscion "+posicion_nBuscar);
        }
        else{
            System.out.println("El numero "+nBuscar+" NO se encuentra en la lista");
        }


        //  ------------ Y USANDO UNICAMENTE METODOS ------------------
        System.out.println("\nUsando unicamente metodos:");
        if( lista.contains(nBuscar) ){ // <<<< El metodo nos da un true o false
            System.out.println("El numero "+nBuscar+" SI se encuentra en la lista, y esta en la poscion "+lista.indexOf(nBuscar) );
        }
        else{
            System.out.println("El numero "+nBuscar+" NO se encuentra en la lista");
        }

    }




    public static void cinco_LISTAS(){
        System.out.println("5. Eliminar un elemento específico de la lista.\n");

        ArrayList<Integer> lista = new ArrayList<>();
        int nEliminar = 20; // Este es el numero que eliminaremos
        boolean eliminado;

        // Agregar 50 números aleatorios entre (1-50) a la lista
        for(int i = 0 ; i < 50 ; i++){
            lista.add( aleatorio.nextInt(50)+1 );
        }

        System.out.println("Usuario, si el numero "+nEliminar+" se encuentra en la lista, sera eliminado de la misma");

        // Imprime la lista
        System.out.println("Lista original: "+lista);

        // Eliminando el número
        // Aqui quiere decir: Si el valor integer de de "nEliminar" se encuentra en la lista, remuevalo de la misma,
        // si no se encuentra en la lista, nos da false, sino true.
        eliminado = lista.remove(Integer.valueOf(nEliminar));

        // Resultado
        if (eliminado) {
            System.out.println("Se eliminó el número " + nEliminar);

            //Imprime la lista actualizada
            System.out.println("Lista final: "+lista);
        } else {
            System.out.println("El número " + nEliminar + " no estaba en la lista");
        }

    }




    public static void seis_LISTAS(){
        System.out.println("6. Ordenar la lista de menor a mayor (Sin funciones). \n");

        ArrayList<Integer> lista = new ArrayList<>();
        int temp; //variable cambiante, para intercambiar entre numeros

        // Agregar 50 números aleatorios entre (1-50) a la lista
        for(int i = 0 ; i < 50 ; i++){
            lista.add( aleatorio.nextInt(50)+1 );
        }

        // Imprime la lista original
        System.out.println("Lista original: "+lista);

        // Ordenando la lista de menor a mayor
        for (int i = 0; i < (lista.size() - 1) ; i++) {
            for (int w = 0; w < (lista.size() - 1) ; w++) {

                if (lista.get(w) > lista.get(w + 1)) {
                    // intercambio
                    temp = lista.get(w);
                    lista.set(w, lista.get(w + 1));
                    lista.set(w + 1, temp);
                }
            }
        }

        // Imprime la lista ordenada
        System.out.println("Lista ordenada: "+lista);
    }




    public static void siete_LISTAS(){
        System.out.println("7. Contar cuántos números son pares dentro de la lista.\n");

        ArrayList<Integer> lista = new ArrayList<>();
        int nPares = 0;

        // Agregar 50 números aleatorios entre (1-50) a la lista
        for(int i = 0 ; i < 50 ; i++){
            lista.add( aleatorio.nextInt(50)+1 );
        }
        // Hace el conteo de los numeros pares que hay en la lista
        for (int i = 0; i < lista.size() ; i++) {
            if( (lista.get(i) % 2) == 0){
                nPares ++;
            }
        }

        // Imprime la lista y la cantidad de numeros pares en la misma
        System.out.println("Lista original: " + lista);
        System.out.println("Habian "+nPares+" numeros pares en la lista");
    }




    public static void ocho_LISTAS(){
        System.out.println("8. Crear un CRUD básico usando ArrayList (agregar, listar, eliminar, actualizar).\n");

        ArrayList<String> productos = new ArrayList<>();
        ArrayList<Double> precios = new ArrayList<>();
        int opcion;
        String nombreProduc;
        double precioProduc;
        boolean errorPrecioNegativo;
        int indice;
        int eliminar;

        do {
            System.out.println("""
                                TIENDA DE COMIDAS RÁPIDAS
            Bienvenido usuario, este programa le permitira administrar el nombre
            y precio de sus productos, porfavor eliga una opcion:
            1. Agregar producto
            2. Mostrar lista actual de productos
            3. Actualizar producto
            4. Eliminar producto
            0. Salir""");
            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {

                case 1: // AGREGAR
                    // Pregunta el nombre y precio del producto
                    System.out.print("Nombre del producto: ");
                    nombreProduc = teclado.nextLine();

                    do {
                        errorPrecioNegativo = false; // reinicia este valor para evaluarlo en la proxima
                        System.out.print("Precio: ");
                        precioProduc = teclado.nextDouble();
                        if (precioProduc < 0){
                            System.out.println("Error, el precio anadido es negativo, intentalo de nuevo");
                            errorPrecioNegativo = true;
                        }
                    } while(errorPrecioNegativo == true);

                    // Anade a la lista los datos ingresados
                    productos.add(nombreProduc);
                    precios.add(precioProduc);
                    break;

                case 2: // MOSTRAR LISTA DE PRODUCTOS
                    // Imprime la lista actual
                    System.out.println("\n--- MENU ---");
                    for (int i = 0; i < productos.size(); i++) {
                        System.out.println((i+1) + " - "+productos.get(i)+" | $" + precios.get(i));
                    }
                    break;

                case 3: // ACTUALIZAR
                    // Pregunta la posicion del producto a actualizar
                    System.out.print("Indice del producto a actualizar: ");
                    indice = teclado.nextInt();
                    teclado.nextLine();

                    // Evalua si la posicion ingresada no es negativa, y esta dentro de la lista de productos:
                    if (indice > 0 && indice <= productos.size()) {
                        System.out.print("Nuevo nombre: ");
                        productos.set((indice-1), teclado.nextLine()); // se resta 1 porque para el usuario no existe el indice 0, para nosotros si

                        System.out.print("Nuevo precio: ");

                        do {
                            errorPrecioNegativo = false; // reinicia este valor para evaluarlo en la proxima
                            System.out.print("Nuevo precio: ");
                            precioProduc = teclado.nextDouble();
                            teclado.nextLine();
                            if (precioProduc < 0){
                                System.out.println("Error, precio negativo, intentalo de nuevo");
                                errorPrecioNegativo = true;
                            }
                        } while(errorPrecioNegativo == true);

                        precios.set((indice-1), precioProduc);
                        teclado.nextLine();
                    } else {
                        System.out.println("Índice inválido, intentalo de nuevo");
                    }
                    break;

                case 4: // ELIMINAR
                    // Pregunta la posicion del producto a actualizar
                    System.out.print("Indice del producto a eliminar: ");
                    eliminar = teclado.nextInt();
                    teclado.nextLine();

                    // Evalua si la posicion ingresada no es negativa, y esta dentro de la lista de productos:
                    if (eliminar > 0 && eliminar <= productos.size()) {
                        productos.remove(eliminar-1); // se resta 1 porque para el usuario no existe el indice 0, para nosotros si
                        precios.remove((eliminar-1));
                    } else {
                        System.out.println("Índice inválido, intentalo de nuevo");
                    }
                    break;
            }

        } while (opcion != 0);
    }



    public static void nueve_LISTAS(){
        System.out.println("9. Crear una lista de objetos (ej: Estudiante con nombre y nota) y mostrar los datos.\n");

        ArrayList<ArrayList<Object>> lista = new ArrayList<>();
        byte cantEstudiantes;
        double nota;
        String nombre;
        boolean notaFueraRango;

        // Pregunta por la cantidad de estudiantes que hay
        System.out.println("Usuario, el siguiente programa le permitira visualizar los nombres y notas de sus estudiantes,\n" +
                "porfavor ingrese la cantidad de estudiantes que hay en total");
        cantEstudiantes = teclado.nextByte();

        // Añade a la lista el nombre y nota de cada estudiante
        for (int i = 0; i < cantEstudiantes; i++) {
            System.out.println("Cual es el nombre del estudiante #"+(i+1)+"?");
            nombre = teclado.next();

            do {
                notaFueraRango = false; // Reinicia el valor para volver a evaluar en la proxima
                System.out.println("Cual es la nota (de 0 a 5) del estudiante #" + (i+1) + "?");
                nota = teclado.nextDouble();
                // Si la nota esta fuera del rango de 0 a 5, le pide que vuela a intentarlo
                if (nota < 0 || nota > 5){
                    System.out.println("Error, nota fuera de rango, vuelva a intentarlo");
                    notaFueraRango = true;
                }
            } while (notaFueraRango == true);

            // Anade a la lista los datos proporcionados
            lista.add(new ArrayList<>( Arrays.asList( nombre , nota ) ));
        }

        // Imprime a los estudiantes y sus notas
        System.out.println(" Estos son los estudiantes y sus notas");
        for (ArrayList<Object> estudiante : lista) {
            System.out.println("Nombre: "+estudiante.get(0)+" | Nota: " + estudiante.get(1));
        }
    }

    // FIN
}