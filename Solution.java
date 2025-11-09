import java.util.*;

public class Solution {
    public static int processResult(int N, int[] maleHeights, int[] femaleHeights) {
        List<Integer> mt = new ArrayList<>(), ms = new ArrayList<>(), ft = new ArrayList<>(), fs = new ArrayList<>();
        
        // Separate males based on preferences: 
        // Positive: Wants shorter; Negative: Wants taller
        for (int h : maleHeights) {
            if (h > 0) mt.add(h); // Male wants shorter
            else ms.add(-h); // Male wants taller (store as positive for easy handling)
        }
        
        // Separate females based on preferences:
        // Positive: Wants shorter; Negative: Wants taller
        for (int h : femaleHeights) {
            if (h > 0) ft.add(h); // Female wants shorter
            else fs.add(-h); // Female wants taller (store as positive for easy handling)
        }
        
        // Sort males and females based on preferences
        Collections.sort(mt); // Males who want shorter females
        Collections.sort(ms); // Males who want taller females
        Collections.sort(ft); // Females who want shorter males
        Collections.sort(fs); // Females who want taller males

        // Match pairs for each scenario
        return makePairs(mt, fs, true) + makePairs(ms, ft, false);
    }

    private static int makePairs(List<Integer> a, List<Integer> b, boolean wantsTaller) {
        int i = 0, j = 0, cnt = 0;
        
        // Try to make pairs based on the condition
        while (i < a.size() && j < b.size()) {
            if ((wantsTaller && b.get(j) > a.get(i)) || (!wantsTaller && b.get(j) < a.get(i))) {
                cnt++; // Valid pair found
                i++; // Move to next male
                j++; // Move to next female
            } else {
                j++; // Move to next female
            }
        }
        return cnt;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] m = new int[N], f = new int[N];
        
        // Input the male and female heights
        for (int i = 0; i < N; i++) m[i] = sc.nextInt();
        for (int i = 0; i < N; i++) f[i] = sc.nextInt();
        
        // Process and output the result
        System.out.println(processResult(N, m, f));
    
    sc.close();
    }
}