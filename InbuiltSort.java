
import java.util.Arrays;

public class InbuiltSort {
     public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
      int arr[]={4,5,7,3,6,1,2};
     // Arrays.sort(arr); -> complete sorting
      Arrays.sort(arr,0,4); //sorting with starting and ending index(excluded).
    printArr(arr);
    }
}
