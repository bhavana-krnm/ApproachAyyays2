public class CircularSubarraySum {
    public static void main(String[] args) {
        int[] arr={5,-3,5};

        int total=0;
        int max=arr[0],min=arr[0];
        int currMax=0,currMin=0;

        for(int i=0;i<arr.length;i++) {
            currMax+=arr[i];

            if(currMax>max) {
                max=currMax;
            }
            if(currMax<0) {
                currMax=0;
            }

            currMin+=arr[i];

            if(currMin<min) {
                min=currMin;
            }
            if(currMin>0) {
                currMin=0;
            }

            total+=arr[i];
        }

        if(max<0) {
            System.out.println(max);
        }
        else {
            int circular=total-min;

            if(circular>max) {
                max=circular;
            }

            System.out.println(max);
        }
    }
}