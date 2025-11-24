import java.util.ArrayList;
import java.util.Scanner;
public class mightBeUseful {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = Integer.parseInt(scan.next());
        ArrayList<Integer> options = new ArrayList<>();
        for (int i = 0; i < num; i++) {
            options.add(Integer.parseInt(scan.next()));
        }
        num = Integer.parseInt(scan.next());
        ArrayList<Integer> answers = new ArrayList<>();
        ArrayList<Integer> coins = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            coins.add(0);
        }
        ArrayList<Integer> toShow = go(0, num, options, coins, answers);
        for (Integer integer : answers) {
            System.out.println(integer);
        }
    }
    public static ArrayList<Integer> go(int index, int num, ArrayList<Integer> options, ArrayList<Integer> coins, ArrayList<Integer> answers){
        if(index >= num){
            StringBuilder temp = new StringBuilder();
            for (int j = 0; j < num; j++) {
                temp.append(coins.get(j));
            }
            answers.add(Integer.parseInt(temp.toString()));
        }
        else {
            for (int j = 0; j < options.size(); j++) {
                coins.set(index,options.get(j));
                go(index + 1, num, options, coins, answers);
            }
        }
        return answers;
    }
}