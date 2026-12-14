package Array.SortingAlgoritham;

public class QuickSort {

    /*
    Quick Sort is a popular sorting algorithm that uses the Divide and Conquer technique to
     sort elements in ascending or descending order.

It works by selecting one element as a Pivot and placing it in its correct position.

After that:
1. Elements smaller than the pivot go to the left.
2. Elements greater than the pivot go to the right.
3. Repeat the same process for left and right subarrays until the array is sorted.
     */


public static void main(String[] args) {
    int arr[]={100,20,80,60,110,50,30};
    quick(arr, 0, arr.length-1);
    for(int n:arr)
    {
        System.out.println(n);
    }
}

public static void quick(int[] arr,int start,int end)
{
    if(start<end)
    {
        int pivotIndex=getPivotIndex(arr, start, end);
        quick(arr, start, pivotIndex-1);
        quick(arr, pivotIndex+1, end);
    }
}

public static int getPivotIndex(int[] arr,int start,int end )
{
    int pivot=arr[start];
    swap(arr,start,end);
    int i=start-1;

    for(int j=start;j<end;j++)
    {
        if(arr[j]<pivot)
        {
            i++;
            swap(arr,i,j);
        }
    }
    swap(arr,i+1,end);
    return i+1;

}

public static void swap(int arr[] ,int i,int j)
{
    int temp=arr[i];
    arr[i]=arr[j];
    arr[j]=temp;
}


    
}
