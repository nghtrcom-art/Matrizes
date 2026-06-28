import java.util.Scanner;

public class matriz {

    public static void main(String[] args){

        //Declaração da matriz e criação do objeto scanner

        int[][] matriz = new int[3][3];

        //Metodo para leitura dos valores digitados pelo usuário
        LerMatriz(matriz);


        //Metodo que exibem os valores digitados pelo usuário.
        exibeMatriz(matriz);
    }
    private static void LerMatriz(int[][] matriz){

        Scanner sc = new Scanner(System.in);
        for (int i = 0; i <matriz.length; i++) {
            for (int j = 0; j < matriz[i].length ; j++) {

                System.out.print("Digite os valores que estarão nos índices: ["+ i +"]" + "[" + j + "] = \n");
                matriz[i][j] = sc.nextInt();

            }
        }

    }
    private static void exibeMatriz(int[][] matriz){

        System.out.println("Esses foram os valores digitados:");
        for (int i = 0; i <matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {

                System.out.print(matriz[i][j] + " ");

            }
            System.out.println();
        }
    }
}
