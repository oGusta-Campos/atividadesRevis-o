//4
class No {
    String texto;
    No ant, prox;

    No(String t) {
        texto = t;
    }
}

class Lista {
    No inicio, fim;

    void inserirInicio(String t) {
        No n = new No(t);
        if (inicio == null) inicio = fim = n;
        else {
            n.prox = inicio;
            inicio.ant = n;
            inicio = n;
        }
    }

    void inserirFim(String t) {
        No n = new No(t);
        if (fim == null) inicio = fim = n;
        else {
            fim.prox = n;
            n.ant = fim;
            fim = n;
        }
    }

    void inserirPosicao(String t, int pos) {
        if (pos <= 1) {
            inserirInicio(t);
            return;
        }
        No aux = inicio;
        int c = 1;
        while (aux != null && c < pos) {
            aux = aux.prox;
            c++;
        }
        if (aux == null) inserirFim(t);
        else {
            No n = new No(t);
            No ant = aux.ant;
            ant.prox = n;
            n.ant = ant;
            n.prox = aux;
            aux.ant = n;
        }
    }

    void remover(int pos) {
        if (inicio == null) return;
        if (pos == 1) {
            inicio = inicio.prox;
            if (inicio != null) inicio.ant = null;
            return;
        }
        No aux = inicio;
        int c = 1;
        while (aux != null && c < pos) {
            aux = aux.prox;
            c++;
        }
        if (aux == null) return;
        No ant = aux.ant;
        No prox = aux.prox;

        if (ant != null) ant.prox = prox;
        if (prox != null) prox.ant = ant;
        if (aux == fim) fim = ant;
    }

    void exibirFrente() {
        No aux = inicio;
        while (aux != null) {
            System.out.println(aux.texto);
            aux = aux.prox;
        }
    }

    void exibirTras() {
        No aux = fim;
        while (aux != null) {
            System.out.println(aux.texto);
            aux = aux.ant;
        }
    }
}

public class EditorTexto {
    public static void main(String[] args) {
        Lista l = new Lista();
        l.inserirInicio("Linha 1");
        l.inserirFim("Linha 2");
        l.inserirPosicao("Inserida no meio", 2);
        l.exibirFrente();
        System.out.println("---");
        l.exibirTras();
    }
}
    /*
     /\_/\  
    ( o.o )  
     >   <
    code by Gustavo
    */