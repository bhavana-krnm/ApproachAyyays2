public class MaximumSumRectangle {
    public static void main(String[] args) {
        int[][] arr={
            {1,2,-1},
            {-3,4,5},
            {2,-1,3}
        };

        int rows=arr.length;
        int cols=arr[0].length;
        int max=Integer.MIN_VALUE;

        for(int left=0;left<cols;left++) {
            int[] temp=new int[rows];

            for(int right=left;right<cols;right++) {
                for(int i=0;i<rows;i++) {
                    temp[i]+=arr[i][right];
                }

                int sum=0;

                for(int i=0;i<rows;i++) {
                    sum+=temp[i];

                    if(sum>max) {
                        max=sum;
                    }

                    if(sum<0) {
                        sum=0;
                    }
                }
            }
        }

        System.out.println(max);
    }
}