package src.RestartPractice.Basics.Arrays;

public class revArray {
    public static void main(String[] args) {
        int arr[] = {10,200,50,3,61,2,77,88,99,9999,1};

        for (int i = arr.length-1;i>=0;i--)
        {
            System.out.println(arr[i]+" ");
        }
    }
}
