public class operators {
    public static void main(String[] args) { // Corrected: added main method
        int a = 2;
        int b = 3;
        int c = 5;
        // The expression is: (a > b) ? (a > c ? a : (b > c) ? b : c) : (b > c ? b : c);
        int result = (a > b) ? (a > c ? a : (b > c) ? b : c) : (b > c ? b : c);
        System.out.println("result:" + result);
    }
}
// Output: result:3
