public class linear_search {
    public static void main(String[] args) {
        int arr[] = {6, 7, 8, 4, 1};
        int num = 10;

        for (int i=0; i < arr.length; i++){
            if(arr[i] == num){
                System.out.println(i);
            }
        }
        System.out.println("Not found");

    }
}
