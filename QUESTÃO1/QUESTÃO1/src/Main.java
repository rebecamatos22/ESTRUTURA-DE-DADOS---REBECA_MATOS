class Node {
    String nome;
    Node proximo;

    public Node(String nome) {
        this.nome = nome;
        this.proximo = null;
    }
}

class FilaEncadeada {
    Node inicio;
    Node fim;

    public void enfileirar(String nome) {
        Node novo = new Node(nome);
        if (fim == null) {
            inicio = novo;
            fim = novo;
        } else {
            fim.proximo = novo;
            fim = novo;
        }
        System.out.println(nome + " entrou na fila");
    }

    public void desenfileirar() {
        if (inicio == null) {
            System.out.println("Fila vazia");
        } else {
            System.out.println(inicio.nome + " saiu da fila");
            inicio = inicio.proximo;
            if (inicio == null) {
                fim = null;
            }
        }
    }

    public void exibir() {
        if (inicio == null) {
            System.out.println("Fila vazia");
        } else {
            Node atual = inicio;
            System.out.print("Fila: ");
            while (atual != null) {
                System.out.print(atual.nome + " ");
                atual = atual.proximo;
            }
            System.out.println();
        }
    }
}

public class Main {
    public static void main(String[] args) {
        FilaEncadeada fila = new FilaEncadeada();

        fila.enfileirar("Rebeca");
        fila.enfileirar("Amanda");
        fila.enfileirar("Lais");
        fila.exibir();

        fila.desenfileirar();
        fila.exibir();

        fila.desenfileirar();
        fila.exibir();
    }
}
