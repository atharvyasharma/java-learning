import java.util.*;
public class TestClass {
    public static void generateResult(int N, long[] t) {
        boolean valid = true;
        long sum = 0;
        for (int i = 0; i < N; i++) sum += t[i];
        for (int i = 0; i < N - 1 && valid; i++) {
            boolean[] digits = new boolean[10];
            for (long x = t[i]; x > 0; x /= 10) digits[(int)(x % 10)] = true;
            if (t[i] == 0) digits[0] = true;
            boolean found = false;
            for (long x = t[i + 1]; x > 0; x /= 10) {
                if (digits[(int)(x % 10)]) { found = true; break; }
            }
            if (t[i+1]==0 && digits[0]) found = true;
            if (!found) valid = false;
        }
        System.out.println(valid ? "true" : "false");
        System.out.println(sum);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        long[] t = new long[N];
        for (int i = 0; i < N; i++) t[i] = sc.nextLong();
        generateResult(N, t);
    

sc.close();
    }
}