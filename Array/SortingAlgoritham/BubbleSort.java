package Array.SortingAlgoritham;

public class BubbleSort {
    

    public static void main(String[] args) {
       int[] arr={50,40,30,20,10}; 
        bubble(arr);

        for(int n:arr)
            System.out.println(n);

    }

    public static void bubble(int[] arr)
    {
        for(int i=0;i<arr.length-1;i++)
        {       boolean isSorted=true;
            for(int j=0;j<arr.length-i-1;j++)
            {
                if(arr[j]>arr[j+1])
                {
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    isSorted=false;
                }
            }
            if(isSorted)
				break;
        }
    }
}
