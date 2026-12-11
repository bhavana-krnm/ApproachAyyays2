public class SmallestMissingPositive {
    public static void main(String[] args) {
        int[] arr={3,4,-1,1};
        int n=arr.length;

        for(int i=0;i<n;i++){
            while(arr[i]>0 && arr[i]<=n && arr[arr[i]-1]!=arr[i]){
                int t=arr[i];
                arr[i]=arr[t-1];
                arr[t-1]=t;
            }
        }

        int ans=n+1;

        for(int i=0;i<n;i++){
            if(arr[i]!=i+1){
                ans=i+1;
                break;
            }
        }

        System.out.println(ans);
    }
}