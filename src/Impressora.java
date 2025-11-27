//5
class Doc {
    String nome;
    int paginas;
    Doc prox;

    Doc(String n, int p) {
        nome = n;
        paginas = p;
    }
}

class FilaDocs {
    Doc inicio, fim;

    void adicionar(String n, int p) {
        Doc d = new Doc(n, p);
        if (inicio == null) inicio = fim = d;
        else {
            fim.prox = d;
            fim = d;
        }
    }

    void processar() {
        if (inicio != null) inicio = inicio.prox;
        if (inicio == null) fim = null;
    }

    void cancelar(String nome) {
        Doc ant = null, aux = inicio;
        while (aux != null && !aux.nome.equals(nome)) {
            ant = aux;
            aux = aux.prox;
        }
        if (aux == null) return;
        if (aux == inicio) inicio = inicio.prox;
        else ant.prox = aux.prox;
        if (aux == fim) fim = ant;
    }

    void mostrar() {
        Doc aux = inicio;
        while (aux != null) {
            System.out.println(aux.nome + " (" + aux.paginas + ")");
            aux = aux.prox;
        }
    }

    int totalPaginas() {
        int s = 0;
        Doc aux = inicio;
        while (aux != null) {
            s += aux.paginas;
            aux = aux.prox;
        }
        return s;
    }
}

public class Impressora {
    public static void main(String[] args) {
        FilaDocs f = new FilaDocs();
        f.adicionar("a.pdf", 10);
        f.adicionar("b.pdf", 5);
        f.mostrar();
        System.out.println(f.totalPaginas());
    }
}

    /*
     /\_/\  
    ( o.o )  
     >   <
    code by Gustavo
    */