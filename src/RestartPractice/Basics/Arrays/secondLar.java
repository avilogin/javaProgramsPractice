package src.RestartPractice.Basics.Arrays;

public class secondLar {
    public static void main(String[] args) {
        int arr[] = {10,200,50,3,61,2,77,88,99,9999};

        //sorting the array

        for (int i =0;i< arr.length;i++)
        {
            for (int j =i+1;j< arr.length;j++)
            {
                if(arr[i]>arr[j])
                {
                    int temp = arr[i];
                    arr[i]= arr[j];
                    arr[j]= temp;
                }
            }
        }

        for(int lar : arr)
        {
            System.out.println(lar +" ");
        }
        System.out.println("Second largest is "+arr[arr.length-2]);
    }
}
