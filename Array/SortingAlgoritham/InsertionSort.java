package Array.SortingAlgoritham;

public class InsertionSort {

    public static void main(String[] args) {
        
        int arr[]={100,90,80,70,60,50};
        insertion(arr);
        for(int n:arr)
        {
            System.out.println(n);
        }
    }

    public static void insertion(int arr[])
    {
        
        for(int i=0;i<arr.length;i++)

            {
                int pivot=arr[i];
                int j=i-1;
                while(j>=0 && arr[j]>pivot)
                {
                    arr[j+1]=arr[j];
                    j--;
                    
                }
                arr[j+1]=pivot;
            }
            
               
    }
    
}
