//3
import java.util.Scanner;

public class SomaDigitos {
    static int soma(int n) {
        if (n < 10) return n;
        return (n % 10) + soma(n / 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(soma(n));
    }
}
    /*
     /\_/\  
    ( o.o )  
     >   <
    code by Gustavo
    */