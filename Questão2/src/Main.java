class Node {
    int numero;
    Node proximo;

    public Node(int numero) {
        this.numero = numero;
        this.proximo = null;
    }
}

class Lista {
    Node inicio;
    Node fim;

    public void adicionar(int numero) {
        Node novo = new Node(numero);
        if (fim == null) {
            inicio = novo;
            fim = novo;
        } else {
            fim.proximo = novo;
            fim = novo;
        }
        System.out.println(numero + " foi colocado na lista");
    }

    public void contarMaioresQue10() {
        int cont = 0;
        Node atual = inicio;
        while (atual != null) {
            if (atual.numero > 10) {
                cont++;
            }
            atual = atual.proximo;
        }
        System.out.println("Tem " + cont + " números maiores que 10");
    }

    public void mostrar() {
        Node atual = inicio;
        System.out.print("Lista: ");
        while (atual != null) {
            System.out.print(atual.numero + " ");
            atual = atual.proximo;
        }
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {
        Lista lista = new Lista();

        lista.adicionar(8);
        lista.adicionar(6);
        lista.adicionar(17);
        lista.adicionar(95);
        lista.adicionar(2);

        lista.mostrar();
        lista.contarMaioresQue10();
    }
}
