import java.util.*;
public class Problem1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int N = sc.nextInt();
            int[] a = new int[N];
            for (int i = 0; i < N; i++) {
                a[i] = sc.nextInt();
            }
            System.out.println(getLexicographicallyGreatestB(a));
        }
        sc.close();
    }
    private static String getLexicographicallyGreatestB(int[] a) {
        int N = a.length;
        List<Integer> bestArrangement = new ArrayList<>();
        int[] maxSuffix = new int[N];
        maxSuffix[N - 1] = a[N - 1];
        for (int i = N - 2; i >= 0; i--) {
            maxSuffix[i] = Math.max(maxSuffix[i + 1], a[i]);
        }
        int maxIndex = 0;
        for (int i = 1; i < N; i++) {
            if (a[i] > maxSuffix[i]) {
                maxIndex = i;
                break;
            }
        }
        for (int i = maxIndex; i < N; i++) {
            bestArrangement.add(a[i]);
        }
        for (int i = 0; i < maxIndex; i++) {
            bestArrangement.add(a[i]);
        }
        StringBuilder result = new StringBuilder();
        for (int num : bestArrangement) {
            result.append(num).append(" ");
        }
        return result.toString().trim();
    }
}
