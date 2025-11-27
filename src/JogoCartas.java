//7
class Carta {
    int valor;
    Carta ant, prox;

    Carta(int v) {
        valor = v;
    }
}

class Deque {
    Carta inicio, fim;

    void inserirInicio(int v) {
        Carta c = new Carta(v);
        if (inicio == null) inicio = fim = c;
        else {
            c.prox = inicio;
            inicio.ant = c;
            inicio = c;
        }
    }

    void inserirFim(int v) {
        Carta c = new Carta(v);
        if (fim == null) inicio = fim = c;
        else {
            fim.prox = c;
            c.ant = fim;
            fim = c;
        }
    }

    void removerInicio() {
        if (inicio == null) return;
        inicio = inicio.prox;
        if (inicio != null) inicio.ant = null;
        else fim = null;
    }

    void removerFim() {
        if (fim == null) return;
        fim = fim.ant;
        if (fim != null) fim.prox = null;
        else inicio = null;
    }

    int frente() {
        return inicio.valor;
    }

    int tras() {
        return fim.valor;
    }

    boolean estaVazio() {
        return inicio == null;
    }

    void inverter() {
        Carta aux = inicio, temp;
        while (aux != null) {
            temp = aux.ant;
            aux.ant = aux.prox;
            aux.prox = temp;
            aux = aux.ant;
        }
        temp = inicio;
        inicio = fim;
        fim = temp;
    }
}

public class JogoCartas {
    public static void main(String[] args) {
        Deque d = new Deque();
        d.inserirFim(1);
        d.inserirFim(2);
        d.inserirFim(3);
        d.inverter();
    }
}

    /*
     /\_/\  
    ( o.o )  
     >   <
    code by Gustavo
    */