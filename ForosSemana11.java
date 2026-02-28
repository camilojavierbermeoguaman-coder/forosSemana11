/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package forossemana11;

/**
 *
 * @author elsa1
 */
import java.util.Scanner; //Esta linea es la que quita el error rojo
public class ForosSemana11 {

    public static void main(String[] args) {
        // Crear una matriz 5x5
        int[][] matriz = new int [5][5];
        Scanner leer = new Scanner(System.in);
        // Bloque 1 Ingreso de datos (Bucles)
        System.out.println("--- Ingreso de datos para la matriz 5x5---");
        for (int i = 0; i < 5; i++){// Para cada fila desde 0 hasta 5
            for (int j = 0; j < 5; j++){// Para cada columna desde 0 hasta 5
                System.out.print("Ingrese el número para la posicíon["+i+"]["+j+"]");
                matriz[i][j] = leer.nextInt();// Guardar el número en la matriz
            }
        }
        // Bloque 2 Mostrar la matriz
        System.out.println("\nMatriz ingresada:");
        for (int i = 0; i < 5; i++){// Para cada fila
            for (int j = 0; j < 5; j++){// Para cada columna 
                // Usamos \t (tabulador)para que se vea como tabla 
                System.out.print(matriz [i][j] + "\t");
            }
            System.out.println();// Saltar de línea al terminar la fila
        }
        leer.close();
    }
    
}
