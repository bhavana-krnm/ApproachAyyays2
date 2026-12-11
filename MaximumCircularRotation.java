public class MaximumCircularRotation {
    public static void main(String[] args) {
        int[] arr={8,3,1,2};

        int sum=0;
        int current=0;

        for(int i=0;i<arr.length;i++) {
            sum+=arr[i];
            current+=i*arr[i];
        }

        int max=current;

        for(int i=1;i<arr.length;i++) {
            current=current-sum+arr.length*arr[i-1];

            if(current>max) {
                max=current;
            }
        }

        System.out.println(max);
    }
}