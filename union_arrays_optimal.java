import java.util.ArrayList;
import java.util.List;

public class union_arrays_optimal {
    public static List<Integer> findUnion(int a[], int b[]){
        List<Integer> result = new ArrayList<>();
        int i=0, j=0;
        int n = a.length, m = b.length;

        while(i < n && j < m){
            if(a[i] <= b[j]){
                addIfUnique(result, a[i]);
                i++;
            } else {
                addIfUnique(result, b[j]);
                j++;
            }
        }

        while(i < n){
            addIfUnique(result, a[i]);
            i++;
        }

        while(j < m){
            addIfUnique(result, b[j]);
            j++;
        }
        return result;
    }
    private static void addIfUnique(List<Integer> result, int val) {
        if(result.isEmpty() || result.get(result.size() -1) != val) {
            result.add(val);
        }        
    }
}
