/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
import java.util.Objects;
import java.util.Scanner;
import java.util.Random;

public class CampoMinado {
    public static String [][] campoLimpo(String[][] limpar){
        for (int i = 0; i < limpar.length; i++) {
            for (int j = 0; j < limpar[0].length; j++) {
                limpar[i][j] = "[ ]";
            }
        }
        return limpar;
    }
    public static String[][] randomizarBomba (String[][] bombas) {
        Random rand = new Random();
        int num_rand;
        for (int i = 0; i < bombas.length; i++) {
            for (int j = 0; j < bombas[0].length; j++) {
                num_rand = rand.nextInt(3)+1;
                if(num_rand>2){
                    bombas[i][j] = "[X]";
                }
            }
        }
        return bombas;
    }
    public static void imprimirJogo(String[][] jogo){
        for (int i = 0; i < jogo.length; i++) {
            if (i==0){
                System.out.println("+----------------------------------+");

            }
            for (int j = 0; j < jogo[0].length; j++) {
                if (j==0) {
                    System.out.print("| ");
                }
                System.out.print(jogo[i][j]+" ");
                if (j==(jogo[0].length-1)){
                    System.out.print(" |");
                }

            }
            if (i==2) {
                System.out.println();
                System.out.println("+----------------------------------+");
            } else {
                System.out.println();
            }

        }
    }

    public static int receberValor (){
        Scanner scanner = new Scanner(System.in);
        int valor;
        System.out.println("Usuário digite o valor:");
        valor = scanner.nextInt();
        return valor;
    }
    public static boolean ConfirmarJogada (String [][]bomba,int linha, int coluna){
        boolean vida;
        if (Objects.equals(bomba[linha-1][coluna-1], "[X]")) {
            vida=false;
        } else {
            vida=true;
        }

        return vida;
    }


    public static void marcarJogada(String [][]campo, int linha, int coluna){
        if (Objects.equals(campo[linha-1][coluna-1], "[ ]")) {
            System.out.println("Posição livre: ["+linha+"] ["+coluna+"]");
            campo[linha-1][coluna-1]= "[-]";
        } else {
            System.out.println("Essa posição já foi usada.");
        }

    }


    public static void main(String[] args) {
        int max_coluna = 8, max_linha = 3;
        int numLinha, numColuna, jogar;
        boolean vida;
        String [][] campo = new String[max_linha][max_coluna];
        String [][] bomba = new String[max_linha][max_coluna];
        System.out.println("Bem-vindo a campo minado usuário");
        do {
            campoLimpo(campo);
            campoLimpo(bomba);
            randomizarBomba(bomba);
            vida=true;
            do {
                imprimirJogo(campo);
                do {


                    System.out.println("Usuário digite a linha escolhida entre 1 a 3");
                    numLinha = receberValor();
                } while (numLinha<1||numLinha>3);
                do {
                    System.out.println("Usuário digite a coluna escolhida entre 1 a 8");
                    numColuna = receberValor();
                } while (numColuna<1||numColuna>8);
                vida=ConfirmarJogada(bomba,numLinha,numColuna);
                if (!vida){
                    campo[numLinha-1][numColuna-1]="[B]";
                    System.out.println("Você morreu");
                    imprimirJogo(campo);
                    System.out.println("As bombas eram: ");
                    imprimirJogo(bomba);

                } else {
                    marcarJogada(campo,numLinha,numColuna);
                    imprimirJogo(campo);
                    System.out.println("Usuário ainda está vivo");
                }
            } while (vida);
            System.out.println("Usuário gostaria de continuar jogando?\nDigite um número diferente de 0");
            jogar = receberValor();
        } while (jogar==0);
    }
}

