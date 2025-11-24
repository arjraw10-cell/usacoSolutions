import java.util.ArrayList;
import java.util.Comparator;

public class Binary {
    public static int upperBound(ArrayList<Integer> arr, int target) {
        int low = 0;
        int high = arr.size();
        while (low < high) {
            int mid = low + (high - low)/2;
            if (arr.get(mid) <= target) {
                low = mid + 1;
            }
            else {
                high = mid;
            }
        }
        return low;
    }
    public static int lowerBound(ArrayList<Integer> arr, int target) {
        int low = 0;
        int high = arr.size();
        while (low < high) {
            int mid = low + (high - low)/2;
            if (arr.get(mid) <= target) {
                low = mid + 1;
            }
            else {
                high = mid;
            }
        }
        return high;
    }
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
        arr.sort(Comparator.comparingInt(a -> a.get(2)));
        arr.sort((a, b) -> (Integer.compare(a.get(2), b.get(2))));
    }
}
