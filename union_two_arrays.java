import java.util.ArrayList;
import java.util.TreeSet;
import java.util.*;

public class union_two_arrays {
    static ArrayList<Integer> findUnion(int a[], int b[]){
        Set<Integer> st = new TreeSet<>();

        for(int i = 0; i<a.length; i++){
            st.add(a[i]);
        }

        for(int i = 0; i<b.length; i++){
            st.add(b[i]);
        }

        ArrayList<Integer> res = new ArrayList<>(st);
        return res;
    }
    public static void main(String[] args){
        int a[] = { 1, 1, 2, 3, 4, 5};
        int b[] = {1, 2, 3, 4, 5, 6};

        ArrayList<Integer> res = findUnion(a, b);

        for(int i = 0; i<res.size(); i++){
            System.out.print(res.get(i) + " ");
        }
    }    
}
