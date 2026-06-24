import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite uma frase: (ou /sair para encerrar):");
        String frase = scanner.nextLine().toLowerCase();

        while (!frase.equalsIgnoreCase("/sair")){
            int qtdA = 0, qtdE = 0, qtdI = 0, qtdO = 0, qtdU = 0;

            String fraseSemEspaco = frase.replace(" ", "");
            String[] letras = fraseSemEspaco.split("");

            System.out.println("Letras da frase:");
            for (int i = 0; i < letras.length ; i++) {
                System.out.println((i + 1) + " - " + letras[i]);
            }

            for (char letra : frase.toCharArray()) {
                switch (letra){
                    case 'a': qtdA++;break;
                    case 'e': qtdE++;break;
                    case 'i': qtdI++;break;
                    case 'o': qtdO++;break;
                    case 'u': qtdU++;break;
                }
            }

            System.out.println("O total de vogais 'A' na frase é " + qtdA);
            System.out.println("O total de vogais 'E' na frase é " + qtdE);
            System.out.println("O total de vogais 'I' na frase é " + qtdI);
            System.out.println("O total de vogais 'O' na frase é " + qtdO);
            System.out.println("O total de vogais 'U' na frase é " + qtdU);

            int total = qtdA + qtdE + qtdI + qtdO + qtdU;

            System.out.println("O total de vogais é " + total);
            System.out.println("\n Digite outra frase (ou /sair para encerrar):");
            frase = scanner.nextLine().toLowerCase();
        }

        scanner.close();
        System.out.println("Programa encerrado!...");
    }
}