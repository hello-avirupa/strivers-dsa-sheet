package src.sorting_algos;
import java.util.Scanner;

public class BubbleSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements you want in your array: ");

        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.print("Enter the elements separated by space: ");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        arr = bubbleSort(arr);

        for(int num: arr){
            System.out.print(num + " ");
        }
    }

    static int[] bubbleSort(int[] arr){
        int n = arr.length;
        for (int i = 0; i < n-1; i++) {
            Boolean swapped = false;
            for (int j = 0; j < n-i-1; j++) {
                if(arr[j] > arr[j+1]){
                    int temp = arr[j+1];
                    arr[j+1] = arr[j];
                    arr[j] = temp;

                    swapped = true;
                }
            }
            if(!swapped)    break;
        }

        return arr;
    }
}


