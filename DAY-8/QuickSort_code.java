import java.util.*;

public class Main{
    public static void quickSort(int [] arr,int left,int right)
    {
        if(left<right)
        {
            int pivot=partition(arr,left,right);
            quickSort(arr,left,pivot-1);
            quickSort(arr,pivot+1,right);
        }
    }
    public static int partition(int []arr,int left,int right)
    {
        int pivot=arr[left];
        int i=left;
        for(int j=left+1;j<=right;j++)
        {
            if(pivot>arr[j])
            {
                i++;
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
        }
        int temp=arr[i];
        arr[i]=pivot;
        arr[left]=temp;
        return i;
    }
    public static void main(String[] args) {
       int [] arr={2,9,8,7,4,5,6,2,3,10};
        System.out.println(Arrays.toString(arr));
        quickSort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
}
