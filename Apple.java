import java.util.*;

public class Apple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int s = sc.nextInt();
        int t = sc.nextInt();
        int a = sc.nextInt();
        int b = sc.nextInt();
        int m = sc.nextInt();
        int n = sc.nextInt();

        int appleCount = 0;
        for (int i = 0; i < m; i++) {
            int pos = a + sc.nextInt();
            if (pos >= s && pos <= t) {
                appleCount++;
            }
        }

        int orangeCount = 0;
        for (int i = 0; i < n; i++) {
            int pos = b + sc.nextInt();
            if (pos >= s && pos <= t) {
                orangeCount++;
            }
        }

        System.out.println(appleCount);
        System.out.println(orangeCount);
        sc.close();
    }
}