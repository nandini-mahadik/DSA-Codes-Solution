import java.util.*;

public class intersectionOfArrs {

    static ArrayList<Integer> findIntersection(int arr1[], int arr2[]) {
        ArrayList<Integer> st = new ArrayList<>();

        int n1 = arr1.length, n2 = arr2.length;

        int visited[] = new int[n2];

        for (int i = 0; i < n1; i++) {
            for (int j = 0; j < n2; j++) {
                if (arr1[i] == arr2[j] && visited[j] == 0) {
                    st.add(arr1[i]);
                    visited[j] = 1;
                    break;
                }

                if (arr2[j] > arr1[i])
                    break;
            }
        }
        ArrayList<Integer> ans = new ArrayList<>(st);
        return ans;
    }

    public static void main(String[] args) {
        int arr1[] = { 1, 2, 2, 3, 3, 4, 5, 6 };
        int arr2[] = { 2, 3, 3, 5, 6, 6, 7 };

        ArrayList<Integer> res = findIntersection(arr1, arr2);

        for (int i = 0; i < res.size(); i++) {
            System.out.print(res.get(i) + " ");
        }
    }
}
