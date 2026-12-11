import java.util.*;

public class ReplaceRank {
    public static void main(String[] args) {
        int[] arr={40,10,20,30};
        int[] sorted=arr.clone();
        int[] result=new int[arr.length];

        Arrays.sort(sorted);

        for(int i=0;i<arr.length;i++){
            int low=0,high=sorted.length-1;
            while(low<=high){
                int mid=(low+high)/2;
                if(sorted[mid]==arr[i]){
                    while(mid>0 && sorted[mid-1]==arr[i]){
                        mid--;
                    }
                    result[i]=mid+1;
                    break;
                }
                else if(sorted[mid]<arr[i]){
                    low=mid+1;
                }
                else{
                    high=mid-1;
                }
            }
        }

        System.out.println(Arrays.toString(result));
    }
}