package tarea.semana.pkg11;

import java.util.Scanner;

public class TareaSemana11 {

    public static void main(String[] args) {

        try (Scanner entrada = new Scanner(System.in)) {
            int[][] matriz = new int[5][5];
            
            System.out.println("Ingrese los valores para la matriz 5x5:");
            
            
            for (int i = 0; i < 5; i++) {
                for (int j = 0; j < 5; j++) {
                    System.out.print("Valor en la posicion (" + j + "): ");
                    matriz[i][j] = entrada.nextInt();
                }
            }
            
            System.out.println("\nMatriz ingresada:");
            
            for (int i = 0; i < 5; i++) {
                for (int j = 0; j < 5; j++) {
                    System.out.printf("%5d", matriz[i][j]);
                }  
                System.out.println();
            }
        }

    }

}
