import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner x = new Scanner(System.in);
        int a = x.nextInt();
        int b = x.nextInt();
        int c = x.nextInt();

        if (a == b && b == c) {
            System.out.println(10000 + 1000 * a);
        }

        else if (a == b || a == c) {
            System.out.println(1000 + 100 * a);
        }

        else if (b == c) {
            System.out.println(1000 + 100 * b);
        }

        else {
            int max = Math.max(a, Math.max(b,c));
            System.out.println(max * 100);
        }
    }
}