package arrayjavaproject;
import java.util.*;

public class movezerotobegin {
    public static void main(String[] args) {
        int arr[] = {50, 0, 10, 40, 0, 20, 30};
        int j=arr.length-1;
        
        for (int i =arr.length-1; i>=0; i--) {
            if (arr[i]!=0) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j--;
            }
        }
        System.out.println("movezerotobegin: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}