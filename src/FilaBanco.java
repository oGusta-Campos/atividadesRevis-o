//1
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class FilaBanco {
    public static void main(String[] args) {
        Queue<Integer> fila = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        int op;

        do {
            op = sc.nextInt();

            if (op == 1) {
                int senha = sc.nextInt();
                fila.add(senha);
            } else if (op == 2) {
                if (!fila.isEmpty()) fila.poll();
            } else if (op == 3) {
                System.out.println(fila.size());
            } else if (op == 4) {
                if (!fila.isEmpty()) System.out.println(fila.peek());
            }

        } while (op != 0);
    }
}
    /*
     /\_/\  
    ( o.o )  
     >   <
    code by Gustavo
    */