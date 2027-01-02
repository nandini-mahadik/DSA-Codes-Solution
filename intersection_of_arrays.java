import java.util.ArrayList;
import java.util.List;

public class intersection_of_arrays {
    public static ArrayList<Integer> findIntersection(int a[] , int b[]){
        int i=0, j=0;
        int n = a.length, m = b.length;

        ArrayList<Integer> result = new ArrayList<>();

        while(i < n && j < m){
            if(a[i] < b[j]){
                i++;
            } else if(b[j] < a[i]){
                j++;   
            }
            else {
                result.add(a[i]);
                i++;
                j++;
            }
        }
        return result;

    }
    public static void main(String[] args) {
        int a[] = { 1, 2, 2, 3, 3, 4, 5, 6 };
        int b[] = { 2, 3, 3, 5, 6, 6, 7 };

        ArrayList<Integer> result = findIntersection(a, b);

        for (int i = 0; i < result.size(); i++) {
            System.out.print(result.get(i) + " ");
        } 
    }
}
