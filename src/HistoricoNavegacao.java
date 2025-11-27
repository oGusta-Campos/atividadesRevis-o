//6
class NoURL {
    String url;
    NoURL prox;

    NoURL(String u) {
        url = u;
    }
}

class PilhaURL {
    NoURL topo;

    void visitar(String u) {
        NoURL n = new NoURL(u);
        n.prox = topo;
        topo = n;
    }

    void voltar() {
        if (topo != null) topo = topo.prox;
    }

    String atual() {
        if (topo == null) return null;
        return topo.url;
    }

    void exibir() {
        NoURL aux = topo;
        while (aux != null) {
            System.out.println(aux.url);
            aux = aux.prox;
        }
    }

    void limpar() {
        topo = null;
    }
}

public class HistoricoNavegacao {
    public static void main(String[] args) {
        PilhaURL p = new PilhaURL();
        p.visitar("google.com");
        p.visitar("youtube.com");
        p.exibir();
    }
}
    /*
     /\_/\  
    ( o.o )  
     >   <
    code by Gustavo
    */