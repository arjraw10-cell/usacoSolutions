import java.util.ArrayList;
import java.util.Scanner;
public class HardestInSilver {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        ArrayList<Integer> answer=new ArrayList<>();
        answer.add(0);
        answer.add(0);
        answer.add(0);
        String s="";
        while (scan.hasNextLine()){
            try {
                s=s+scan.nextLine()+"\n";
            } catch (Exception e) {
                break;
            }
        }
//        s=scan.nextLine();
        for (int i = 0; i < s.length(); i++) {
            ArrayList<Integer> even=lengthEvenPalindrome(s, i);
            ArrayList<Integer> odd=lengthOddPalindrome(s, i);
            if(even.get(2)>answer.get(2)){
                answer=even;
            }
            if(odd.get(2)>answer.get(2)){
                answer=odd;
            }
        }
        System.out.println(answer.get(2));
        String toPrint=s.substring(answer.get(0), answer.get(1)+1);
        while (!Character.isLetter(toPrint.charAt(0))){
            toPrint=toPrint.substring(1);
        }
        while (!Character.isLetter(toPrint.charAt(toPrint.length()-1))){
            toPrint=toPrint.substring(0,toPrint.length()-1);
        }
        System.out.println(toPrint);
    }
    public static ArrayList<Integer> lengthOddPalindrome(String s, Integer integer){
        ArrayList<Integer> toReturn=new ArrayList<>();
        int i=integer+1;
        int j=integer-1;
        int total=0;
        if(Character.isLetter(s.charAt(integer))){
            total=1;
        }
        while (j>=0 && i<=s.length()-1){
            while (!Character.isLetter(s.charAt(i))) {
                if (i<s.length()-1) {
                    i++;
                }
                else{
                    break;
                }
            }
            while (!Character.isLetter(s.charAt(j))) {
                if (j>0) {
                    j--;
                }
                else{
                    break;
                }
            }
            if(s.charAt(i)==s.charAt(j) || Character.toUpperCase(s.charAt(i))==s.charAt(j) || Character.toUpperCase(s.charAt(j))==s.charAt(i)){
                total=total+2;
                i++;
                j--;
            }
            else{
                break;
            }
        }
        toReturn.add(j + 1);
        toReturn.add(i - 1);
        toReturn.add(total);
        return toReturn;
    }
    public static ArrayList<Integer> lengthEvenPalindrome(String s, Integer integer){
        ArrayList<Integer> toReturn=new ArrayList<>();
        int i=integer+1;
        int j=integer;
        int total=0;
        while (j>=0 && i<=s.length()-1) {
            while (!Character.isLetter(s.charAt(i))) {
                if (i<s.length()-1) {
                    i++;
                }
                else{
                    break;
                }
            }
            while (!Character.isLetter(s.charAt(j))) {
                if (j>0) {
                    j--;
                }
                else{
                    break;
                }
            }
            if (s.charAt(i) == s.charAt(j) || Character.toUpperCase(s.charAt(i)) == s.charAt(j) || Character.toUpperCase(s.charAt(j)) == s.charAt(i)) {
                total = total + 2;
                i++;
                j--;
            } else {
                break;
            }
        }
        toReturn.add(j+1);
        toReturn.add(i-1);
        toReturn.add(total);
        return toReturn;
    }
}
