import java.util.Random;

public class Main {
    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("INICIANDO TESTE COM N = 4");
        System.out.println("========================================");
        executarTeste(4, 100);

        System.out.println("\n\n========================================");
        System.out.println("INICIANDO TESTE COM N = 5");
        System.out.println("========================================");
        executarTeste(5, 100);
    }

    public static void executarTeste(int ordem, int qtdInsercoes) {
        Bmais arvore = new Bmais(ordem);
        Random gerador = new Random();

        System.out.println("Inserindo " + qtdInsercoes + " elementos...");

        for (int i = 0; i < qtdInsercoes; i++) {
            int valor = gerador.nextInt(500);
            arvore.inserir(valor, i);
        }

        arvore.exibirFolhas();
        arvore.in_ordem();
    }
}