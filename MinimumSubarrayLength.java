public class MinimumSubarrayLength {
    public static void main(String[] args) {
        int[] arr={2,3,1,2,4,3};
        int k=7;

        int left=0;
        int sum=0;
        int min=arr.length+1;

        for(int right=0;right<arr.length;right++) {
            sum+=arr[right];

            while(sum>=k) {
                int length=right-left+1;

                if(length<min) {
                    min=length;
                }

                sum-=arr[left];
                left++;
            }
        }

        if(min==arr.length+1) {
            min=0;
        }

        System.out.println(min);
    }
}