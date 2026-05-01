import java.util.Random;
import java.util.Scanner;

public class Main {
    static Scanner teclado = new Scanner (System.in);
    static Random aleatorio = new Random();
    static byte escogeMenu;

    public static void main(String[] args) {
        // ----------------- INICIO ALGORITMO---------------------------------------------------------------------------
        /*do{
            System.out.println("""
                    Bienvenido, porfavor ingrese a que ejercicios quieres acceder,
                    MATRICES (1), ARRAYS (2), para salir (3)""");
            escogeMenu = teclado.nextByte();
            switch (escogeMenu) {
                case 1: // MATRICES
                    break;
                case 2: // ARRAYS
                    break;
                case 3: //SALIR
                    break;
            }
        }while(escogeMenu != 3);*/
        do{
            // ----------------- TALLER MATRICES -----------------------------------------------------------------------
            System.out.println("""
                    Bienvenido, porfavor ingrese el numero del ejercicio de MATRICES a 
                    ejecutar (1 al 10), para salir digite 11""");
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

    // ---------------------------------------------------------------------------------------------------------------------------------
    public static void unoMATRIZ(){
        // ************************************
        System.out.println("1. Crear una matriz de 3x3, llenarla con números ingresados por el usuario y mostrarla\n" +
                            "en pantalla.");
        // ************************************

        int[][] matriz = new int[3][3];

        // Da valores a cada posicion de la matriz
        for(int f = 0 ; f < matriz.length ; f++){
            for(int c = 0 ; c < matriz[f].length ; c++){
                System.out.println("Porfavor ingrese el valor de la matriz en la poscion ["+f+"]["+c+"]");
                matriz [f][c] = teclado.nextInt();
            }
        }
        // Imprime valroes
        System.out.println("Estos fueron los valores de la matriz");
        for(int f = 0 ; f < matriz.length ; f++){
            for(int c = 0 ; c < matriz[f].length ; c++){
                System.out.print(matriz[f][c] + " ");
            }
            System.out.println("");
        }
    }
    // ---------------------------------------------------------------------------------------------------------------------------------
    public static void dosMATRIZ(){
        // ************************************
        System.out.println("2. Calcular la suma de todos los elementos de una matriz de 3x3");
        // ************************************

        int [][] matriz = new int [3][3];
        int suma = 0;

        // Asigna valores aleatorios a cada posicion de la matriz, con numeros del 1 al 9
        for(int f = 0 ; f < matriz.length ; f++){
            for(int c = 0 ; c < matriz[f].length ; c++){
                matriz[f][c] = aleatorio.nextInt(9)+1;
            }
        }

        // Imprime valores, y un contador llamado "suma", va sumando cada valor de la matriz
        System.out.println("Estos fueron los valores de la matriz");
        for(int f = 0 ; f < matriz.length ; f++){
            for(int c = 0 ; c < matriz[f].length ; c++){
                System.out.print(matriz[f][c] + " ");
            }
            System.out.println("");
        }

        // Suma los valores
        for(int f = 0 ; f < matriz.length ; f++){
            for(int c = 0 ; c < matriz[f].length ; c++){
                suma += matriz[f][c];
            }
        }

        System.out.println("La suma de los valores de la matriz 3x3 es de: "+suma+" unidades");
    }
    // ---------------------------------------------------------------------------------------------------------------------------------
    public static void tresMATRIZ(){
        // ************************************
        System.out.println("3. Mostrar el número mayor y el menor dentro de una matriz");
        // ************************************

        int [][] matriz = new int [2][2];

        // Asigna valores aleatorios a cada posicion de la matriz, con numeros del 1 al 9
        for(int f = 0 ; f < matriz.length ; f++){
            for(int c = 0 ; c < matriz[f].length ; c++){
                matriz[f][c] = aleatorio.nextInt(9)+1;
            }
        }

        // Imprime valores, y un contador llamado "suma", va sumando cada valor de la matriz
        System.out.println("Estos fueron los valores de la matriz");
        for(int f = 0 ; f < matriz.length ; f++){
            for(int c = 0 ; c < matriz[f].length ; c++){
                System.out.print(matriz[f][c] + " ");
            }
            System.out.println("");
        }
    }
    // ---------------------------------------------------------------------------------------------------------------------------------
    public static void cuatroMATRIZ(){
        // ************************************
        System.out.println("4. Mostrar la suma de cada fila de una matriz.");
        // ************************************
    }
    // ---------------------------------------------------------------------------------------------------------------------------------
    public static void cincoMATRIZ(){
        // ************************************
        System.out.println("5. Mostrar la suma de cada columna de una matriz.");
        // ************************************
    }
    // ---------------------------------------------------------------------------------------------------------------------------------
    public static void seisMATRIZ(){
        // ************************************
        System.out.println("6. Buscar un número dentro de la matriz e indicar su posición (fila y columna).");
        // ************************************
    }
    // ---------------------------------------------------------------------------------------------------------------------------------
    public static void sieteMATRIZ(){
        // ************************************
        System.out.println("7. Mostrar la diagonal principal y la diagonal secundaria.");
        // ************************************
    }
    // ---------------------------------------------------------------------------------------------------------------------------------
    public static void ochoMATRIZ(){
        // ************************************
        System.out.println("8. Transponer una matriz (intercambiar filas por columnas).");
        // ************************************
    }
    // ---------------------------------------------------------------------------------------------------------------------------------
    public static void nueveMATRIZ(){
        // ************************************
        System.out.println("9. Multiplicar dos matrices 3x3.");
        // ************************************
    }
    // ---------------------------------------------------------------------------------------------------------------------------------
    public static void diezMATRIZ(){
        // ************************************
        System.out.println("10. Crear un sistema de notas usando una matriz (filas = estudiantes, columnas = notas)\n" +
                        "y calcular el promedio por estudiante.");
        // ************************************
    }
    // ---------------------------------------------------------------------------------------------------------------------------------
}