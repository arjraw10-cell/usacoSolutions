import java.util.*;
public class hardestProblemEver {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String bessie = "bessie";
        int curIndex = 6;
        ArrayList<ArrayList<Integer>> positionsOfBessie = new ArrayList<>();
        ArrayList<Integer> temp = new ArrayList<>();
        s = s + "a";
        for (int i = 0; i < s.length(); i++) {
            if (curIndex == 6){
                curIndex = 0;
                temp.add(i);
                positionsOfBessie.add((ArrayList<Integer>) temp.clone());
                temp.clear();
            }
            if ( ((Character) s.charAt(i)).equals(bessie.charAt(curIndex)) ) {
                if(curIndex == 0){
                    temp.add(i);
                }
                curIndex++;
            }
        }
        if(temp.size() > 1){
            positionsOfBessie.add((ArrayList<Integer>) temp.clone());
        }
        positionsOfBessie.remove(0);
        s = s.substring(0, s.length()-1);
        System.out.println(positionsOfBessie);
        int total = 0;
        for (int i = 0; i < positionsOfBessie.size(); i++) {
            for (int j = 0; j < positionsOfBessie.size(); j++) {
                if (i < j) {
                    ArrayList<Integer> left = positionsOfBessie.get(i);
                    ArrayList<Integer> right = positionsOfBessie.get(j);
                    if (j == positionsOfBessie.size() - 1 && i == 0){
                        total = total + ((right.get(1) - left.get(1))*(j-i)*(s.length()-right.get(1) + left.get(0) + 1));
                    }
                    else if (i == 0) {
                        total = total + ((right.get(1) - left.get(1))*(j-i)*(left.get(0) + 1));
                        System.out.println(total + " : I = " + i + " , J = " + j);
                    }
                    else if (j == positionsOfBessie.size() - 1) {
                        total = total + ((right.get(1) - left.get(1))*(j-i)*(s.length()-right.get(1)));
                        System.out.println(total + " : I = " + i + " , J = " + j);
                    }
                    else {
                        total = total + ((right.get(1) - left.get(1) + 1)*(j-i));
                        System.out.println(total + " : I = " + i + " , J = " + j);
                    }
                }
                else if (i > j) {
                    ArrayList<Integer> right = positionsOfBessie.get(i);
                    ArrayList<Integer> left = positionsOfBessie.get(j);
                    if (i == positionsOfBessie.size() - 1 && j == 0){
                        total = total + ((right.get(0) - left.get(0))*(i-j)*(s.length()-right.get(1) + left.get(0) + 1));
                    }
                    else if (j == 0) {
                        total = total + ((right.get(0) - left.get(0))*(i-j)*(left.get(0) + 1));
                        System.out.println(total + " : I = " + i + " , J = " + j);
                    }
                    else if (i == positionsOfBessie.size() - 1) {
                        total = total + ((right.get(0) - left.get(0))*(i-j)*(s.length()-right.get(1)));
                        System.out.println(total + " : I = " + i + " , J = " + j);
                    }
                    else {
                        total = total + ((right.get(0) - left.get(0) + 1)*(i-j));
                        System.out.println(total +  " : I = " + i + " , J = " + j);
                    }
                }
            }
        }
        System.out.println(total);
    }
}
