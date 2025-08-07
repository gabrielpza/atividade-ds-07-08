public class Main {


    static class Peca {
        String nome;
        int estoque;

        Peca(String nome, int estoque) {
            this.nome = nome;
            this.estoque = estoque;
        }
    }

    public static void main(String[] args) {
        
        Peca[] pecas = new Peca[5];
        pecas[0] = new Peca("parafuso", 8);
        pecas[1] = new Peca("porca", 15);
        pecas[2] = new Peca("arruela", 5);
        pecas[3] = new Peca("prego", 20);
        pecas[4] = new Peca("porca Borboleta", 9);

        int somaEstoque = 0;

        System.out.println("peças com estoque abaixo de 10 unidades:");
        for (int i = 0; i < pecas.length; i++) {
            if (pecas[i].estoque < 10) {
                System.out.println("- " + pecas[i].nome + ": " + pecas[i].estoque + " unidades");
            }
            somaEstoque += pecas[i].estoque;
        }

        double mediaEstoque = (double) somaEstoque / pecas.length;
        System.out.println("\nEstoque médio: " + mediaEstoque);
    }
}