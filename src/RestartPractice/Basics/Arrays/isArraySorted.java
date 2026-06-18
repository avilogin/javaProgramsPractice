package src.RestartPractice.Basics.Arrays;

public class isArraySorted {
    public static void main(String[] args) {
        int arr[] = {10,200,50,3,61,2,77,88,99,9999};

       boolean isSorted =  true;
        for (int i =0;i< arr.length-1;i++)
        {
            if(arr[i]>arr[i+1])
            {
                isSorted =  false;
                break;
            }
        }


        if (isSorted)
        {
            System.out.println("Array is sorted");
        }
        else
        {
            System.out.println("Array is not Sorted");
        }

    }
}
