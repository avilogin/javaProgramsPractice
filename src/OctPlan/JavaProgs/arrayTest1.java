package src.OctPlan.JavaProgs;

public class arrayTest1 {
    public static void main(String[] args) {
        int[] arr = new int[] {1, 2, 3, 4, 5,66,33,88,55,22,44,77};

        System.out.println("Printing array");
        for (int i =0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        System.out.println("Largest in array");
        int max = arr[0];
        for (int i=1;i< arr.length;i++)
        {
            if(arr[i]>max)
            {
                max =  arr[i];
            }
        }
        System.out.println("Largest in array is "+max);

        System.out.println();
        System.out.println("Reversing array");
        for (int j=arr.length-1;j>=0;j--)
        {
            System.out.print(arr[j]+" ");
        }
        System.out.println();
        System.out.println("Ascending Sorting");

        for (int k =0;k<arr.length;k++)
        {
            for (int p=k+1;p<arr.length;p++)
            {
                if (arr[k]>arr[p])
                {
                    int temp = arr[k];
                    arr[k]=arr[p];
                    arr[p]=temp;
                }
            }
        }

        System.out.println("Sorted array ");
        for (int l:arr)
        {
            System.out.print(l+" ");
        }

    }
}
