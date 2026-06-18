package src.RestartPractice.Basics.Arrays;

public class smallest {
    public static void main(String[] args) {
        int arr[] = {10,200,50,3,61,2,77,88,99,9999,1};

        int small= arr[0];
        for (int i =1;i< arr.length;i++)
        {
            if (arr[i]<small)
            {
                small = arr[i];
            }
        }
        System.out.println("Smallest is "+small);
    }
}
