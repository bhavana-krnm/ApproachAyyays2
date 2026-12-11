public class KthLargest {
    public static void main(String[] args) {
        int[] arr={7,10,4,3,20,15};
        int k=3;

        for(int i=0;i<k;i++) {
            int max=i;

            for(int j=i+1;j<arr.length;j++) {
                if(arr[j]>arr[max]) {
                    max=j;
                }
            }

            int t=arr[i];
            arr[i]=arr[max];
            arr[max]=t;
        }

        System.out.println(arr[k-1]);
    }
}