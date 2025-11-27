//2
import java.util.Scanner;

class Pilha {
    private int topo = -1;
    private int[] dados = new int[100];

    void empilhar(int e) {
        dados[++topo] = e;
    }

    int desempilhar() {
        return dados[topo--];
    }

    boolean estaVazia() {
        return topo == -1;
    }
}

public class BinarioPilha {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Pilha p = new Pilha();

        while (n > 0) {
            p.empilhar(n % 2);
            n /= 2;
        }

        while (!p.estaVazia()) {
            System.out.print(p.desempilhar());
        }
    }
}
    /*
     /\_/\  
    ( o.o )  
     >   <
    code by Gustavo
    */