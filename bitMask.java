public class bitMask {
    public static void main(String[] args) {
        int[] items = {4, 7, 5};
        int N = items.length;
        int total = 0;
        for (int mask = 0; mask < Math.pow(2, N); mask++) {
            for (int i = 0; i < N; i++) {
                if ((mask / (int)Math.pow(2, i)) % 2 == 1) {
                    total = total + items[i];
                }
            }
            System.out.println();
        }
    }
}