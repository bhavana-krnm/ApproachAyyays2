public class MaximumDistance {
    public static void main(String[] args) {
        int[] arr={1,2,3,1,4,1};
        int max=0;

        for(int i=0;i<arr.length;i++) {
            for(int j=i+1;j<arr.length;j++) {
                if(arr[i]==arr[j]) {
                    int diff=j-i;

                    if(diff>max) {
                        max=diff;
                    }
                }
            }
        }

        System.out.println(max);
    }
}