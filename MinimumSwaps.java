public class MinimumSwaps {
    public static void main(String[] args) {
        int[] arr={2,1,5,6,3};
        int k=3;

        int good=0;

        for(int i=0;i<arr.length;i++) {
            if(arr[i]<=k) {
                good++;
            }
        }

        int bad=0;

        for(int i=0;i<good;i++) {
            if(arr[i]>k) {
                bad++;
            }
        }

        int min=bad;

        for(int i=good;i<arr.length;i++) {
            if(arr[i-good]>k) {
                bad--;
            }

            if(arr[i]>k) {
                bad++;
            }

            if(bad<min) {
                min=bad;
            }
        }

        System.out.println(min);
    }
}