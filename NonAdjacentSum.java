public class NonAdjacentSum {
    public static void main(String[] args) {
        int[] arr={3,2,7,10};

        int prev2=0;
        int prev1=0;

        for(int i=0;i<arr.length;i++) {
            int pick=arr[i]+prev2;
            int notPick=prev1;

            int curr=Math.max(pick,notPick);

            prev2=prev1;
            prev1=curr;
        }

        System.out.println(prev1);
    }
}