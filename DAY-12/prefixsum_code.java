import java.sql.SQLOutput;
import java.util.*;

public class Main{
    public static void main(String[] args) {
        int [] arr=new int []{4,3,3,2,1,7};
        System.out.println(Arrays.toString(arr));
        int [] prefix=new int [arr.length];
        prefix[0]=arr[0];
        for(int i=1;i<arr.length;i++)
            prefix[i]=prefix[i-1]+arr[i];
        System.out.println(Arrays.toString(prefix));
    }
}
