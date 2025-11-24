import java.util.ArrayList;
public class sorting {
    public static ArrayList<Integer> sort(ArrayList<Integer> arrayList) {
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
        return arrayList;
    }
    public static void swap(ArrayList<Integer> arr,Integer a,Integer b){
        Integer oldA=arr.get(a);
        arr.set(a,arr.get(b));
        arr.set(b,oldA);
    }
}