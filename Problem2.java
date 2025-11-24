import java.util.*;

public class Problem2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        long A = sc.nextLong(), B = sc.nextLong();
        Map<Long, Long> cowMap = new HashMap<>();
        for (int i = 0; i < N; i++) {
            long ni = sc.nextLong(), di = sc.nextLong();
            cowMap.put(di, ni);
        }
        sc.close();
        List<Long> sortedIDs = new ArrayList<>(cowMap.keySet());
        Collections.sort(sortedIDs);
        long maxPairs = 0;
        Map<Long, Long> remainingCows = new HashMap<>(cowMap);
        for (long d : sortedIDs) {
            if (!remainingCows.containsKey(d) || remainingCows.get(d) == 0) continue;
            long countD = remainingCows.get(d);
            long pairID = A - d;
            if (pairID != d && remainingCows.containsKey(pairID) && remainingCows.get(pairID) > 0) {
                long pairs = Math.min(countD, remainingCows.get(pairID));
                maxPairs += pairs;
                remainingCows.put(d, countD - pairs);
                remainingCows.put(pairID, remainingCows.get(pairID) - pairs);
                countD -= pairs;
            }
            pairID = B - d;
            if (pairID != d && remainingCows.containsKey(pairID) && remainingCows.get(pairID) > 0) {
                long pairs = Math.min(countD, remainingCows.get(pairID));
                maxPairs += pairs;
                remainingCows.put(d, countD - pairs);
                remainingCows.put(pairID, remainingCows.get(pairID) - pairs);
                countD -= pairs;
            }
            if (countD > 1 && (2 * d == A || 2 * d == B)) {
                long selfPairs = countD / 2;
                maxPairs += selfPairs;
                remainingCows.put(d, countD % 2);
            }
        }
        System.out.println(maxPairs);
    }
}
