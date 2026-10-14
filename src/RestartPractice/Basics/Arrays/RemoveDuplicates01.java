package src.RestartPractice.Basics.Arrays;

public class RemoveDuplicates01 {

    public static void main(String[] args) {

        int [] arr = new int [] {1, 2, 3, 4, 5,66,33,44,55,22,44,77,5,9,2,5,7,88,22,7,7};
        //sorting
        System.out.println("Before sorting");
        for (int ar1 :arr)
        {
            System.out.print(ar1+" ");
        }

        for (int i =0;i< arr.length;i++)
        {
            for (int j=i+1;j< arr.length;j++)
            {
                if (arr[i]>arr[j])
                {
                    int temp =arr[i];
                    arr[i]= arr[j];
                    arr[j]=temp;
                }
            }
        }
        System.out.println("\nAfter sorting");
        for (int ar2 :arr)
        {
            System.out.print(ar2+" ");
        }

        //removing duplicates
        int[] uni = new int [arr.length];

        int j =0;
        uni[j]= arr[0];

        for(int k =1;k< arr.length;k++)
        {
            if (arr[k] != arr[k-1])
            {
                j++;
                uni[j]=arr[k];
            }
        }

        System.out.println("\nAfter removing duplicates");
        for (int p =0;p<=j;p++)
        {
            System.out.print(uni[p]+" ");
        }
    }
}
