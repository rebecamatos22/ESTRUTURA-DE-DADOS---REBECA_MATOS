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
        System.out.println(numero + " colocado na lista");
    }
    public void somarMaioresMenores() {
        int somaMaiores = 0;
        int somaMenores = 0;
        Node atual = inicio;

        while (atual != null) {
            if (atual.numero > 10) {
                somaMaiores += atual.numero;
            } else {
                somaMenores += atual.numero;
            }
            atual = atual.proximo;
        }
        System.out.println("Soma dos maiores que 10: " + somaMaiores);
        System.out.println("Soma dos menores ou iguais a 10: " + somaMenores);
    }
    pulic void mostrar() {
        Node atual = inicio;
        System.out.print("Lista: ");
        while (atual != null) {
            System.out.print(atual.numero + " ");
            atual = atual.proximo;
        }
        System.out.println();
    }
}

public class App {
    public static void main(String[] args) {
        Lista lista = new Lista();

        lista.adicionar(3);
        lista.adicionar(22);
        lista.adicionar(1);
        lista.adicionar(14);
        lista.adicionar(4);
        lista.mostrar();
        lista.somarMaioresMenores();
    }
}
