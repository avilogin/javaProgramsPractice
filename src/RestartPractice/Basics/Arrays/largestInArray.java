package src.RestartPractice.Basics.Arrays;

public class largestInArray {
    public static void main(String[] args) {
        int arr[] = {10,200,50,3,61,2};
        //find largest
        int max =  arr[0];
        for(int i=1;i<arr.length;i++)
        {
            if(arr[i]>max)
            {
                max = arr[i];
            }
        }

        System.out.print("Largest number in array is "+max);
    }




}
