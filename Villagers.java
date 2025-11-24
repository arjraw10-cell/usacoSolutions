import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Villagers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        while (t > 0){
            t--;
            int n = scanner.nextInt();
            ArrayList<Integer> a = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                a.add(scanner.nextInt());
            }
            Collections.sort(a);
            int total = 0;
            if( n % 2 == 1){
                total += a.get(0);
                a.remove(0);
                n--;
            }
            for (int i = 0; i < n; i++) {
                if(i % 2 == 1){
                    total += a.get(i);
                }
            }
            System.out.println(total);
        }
    }
}
