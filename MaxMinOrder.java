public class MaxMinOrder {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6};
        int[] result=new int[arr.length];

        int left=0;
        int right=arr.length-1;

        for(int i=0;i<arr.length;i++) {
            if(i%2==0) {
                result[i]=arr[right];
                right--;
            }
            else {
                result[i]=arr[left];
                left++;
            }
        }

        for(int i=0;i<result.length;i++) {
            System.out.print(result[i]+" ");
        }
    }
}