package Array.SortingAlgoritham;

public class SelectionSort {
    

    public static void main(String[] args) {
        int arr[]={50,40,30,20,10};
        selection(arr);
        for(int n:arr)
        {
            System.out.println(n);
        }
    }

    public static void selection(int arr[])
    {
        for(int i=0;i<arr.length;i++)
        {
             int min=arr[i];
              int minIndex=i;

              for(int j=i+1;j<arr.length;j++)
              {
                if(arr[j]<min)
                {
                    min=arr[j];
                    minIndex=j;
                }
              }
              arr[minIndex]=arr[i];
              arr[i]=min;
        }
    }
}
