package src.RestartPractice.Basics.Arrays;

public class maxInArray {

    public static void main(String[] args) {
        int arr[] = {10,200,50,3,61,2,77,88,99,9999};
        int max = arr[0];

        for (int i =1;i< arr.length;i++)
        {
            if(arr[i]>max)
            {
                max= arr[i];
            }
        }

        System.out.println("Largest in array is "+max);
    }
}
