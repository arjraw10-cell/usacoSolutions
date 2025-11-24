import java.util.*;
public class TestHelp {
    public static void main(String[] args) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        Random random =  new Random();
        for (int i = 0; i < 10; i++) {
            arrayList.add(random.nextInt(0, 10));
        }
        for (int i = 0; i < 10; i++) {
            int total = 0;
            for (int j = 0; j < 10; j++) {
                System.out.print(arrayList.get(j) - i + " ");
                total = total + Math.abs(arrayList.get(j) - i);
            }
            System.out.println();
            System.out.println(total + ": When subtracted by, " + i);
            System.out.println();
        }
        Collections.sort(arrayList);
        System.out.println("\n\nThe median is " + Math.round((float) (arrayList.get(5) + arrayList.get(4)) /2));
    }
}
