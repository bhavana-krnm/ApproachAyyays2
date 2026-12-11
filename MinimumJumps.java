public class MinimumJumps {
    public static void main(String[] args) {
        int[] arr={2,3,1,1,4};

        int jumps=0;
        int end=0;
        int farthest=0;

        for(int i=0;i<arr.length-1;i++) {
            if(i>farthest) {
                jumps=-1;
                break;
            }

            farthest=Math.max(farthest,i+arr[i]);

            if(i==end) {
                jumps++;
                end=farthest;
            }

            if(end>=arr.length-1) {
                break;
            }
        }

        if(end<arr.length-1) {
            jumps=-1;
        }

        System.out.println(jumps);
    }
}