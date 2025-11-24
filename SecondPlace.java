import java.util.ArrayList;
import java.util.Scanner;
public class SecondPlace {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int numAcorns=Integer.parseInt(scan.next());
        int numShots=Integer.parseInt(scan.next());
        ArrayList<Integer> hit=new ArrayList<>();
        for (int i = 0; i < numAcorns; i++) {
            hit.add(Integer.parseInt(scan.next()));
        }
        int power=1;
        sort(hit);
        while(true){
            Integer ans=doesWork(hit,numShots,power,hit);
            if(ans==-1){
                if(power==77){
                    String debugging="Debug";
                }
                if(doesWork(hit,numShots,power-1,hit)==-1){
                    power=power-1;
                }
                else{
                    System.out.println(power);
                    System.exit(0);
                }
            }
            else{
                power=ans;
            }
        }
    }
    public static Integer doesWork(ArrayList<Integer> realAcorns,Integer numShots,Integer power, ArrayList<Integer> originalAcorns){
        if (numShots>0) {
            ArrayList<Integer> acorns=(ArrayList<Integer>) realAcorns.clone();
            if(acorns.isEmpty()){
                return -1;
            }
            else if(acorns.size()==1){
                return -1;
            }
            else{
                int inBetween=findInBetween(acorns, acorns.get(0)+power*2);
                if(inBetween==1){
                    return Math.round((float) (acorns.get(1) - acorns.get(0)) /2);
                }
                else {
                    for (int i = 0; i < inBetween; i++) {
                        acorns.remove(0);
                    }
                    return doesWork(acorns,numShots-1, power, originalAcorns);
                }
            }
        }
        else{
            if(realAcorns.isEmpty()){
                return -1;
            }
            else {
                return realAcorns.get(realAcorns.size() - 1) - realAcorns.get(0);
            }
        }
    }
    public static Integer findInBetween(ArrayList<Integer> arr, Integer top){
        int i=0;
        Integer total=0;
        while(i<arr.size() && arr.get(i)<=top){
            i++;
            total++;
        }
        return total;
    }
    public static void sort(ArrayList<Integer> arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            for (int j = 1; j < arrayList.size(); j++) {
                if(i>j){
                    if(arrayList.get(i)< arrayList.get(j)){
                        swap(arrayList,i,j);
                    }
                }
                else if(j==i){
                    break;
                }
                else{
                    if(arrayList.get(i)> arrayList.get(j)){
                        swap(arrayList,i,j);
                    }
                }
            }
        }
    }
    public static void swap(ArrayList<Integer> arr,Integer a,Integer b){
        Integer oldA=arr.get(a);
        arr.set(a,arr.get(b));
        arr.set(b,oldA);
    }
}