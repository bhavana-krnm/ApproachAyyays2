import java.util.Arrays;

public class MaximumOccurring {
    public static void main(String[] args) {
        int[] arr={4,2,4,3,2,4,2};

        Arrays.sort(arr);

        int maxCount=0;
        int answer=arr[0];

        for(int i=0;i<arr.length;) {
            int count=0;
            int j=i;

            while(j<arr.length && arr[j]==arr[i]) {
                count++;
                j++;
            }

            if(count>maxCount) {
                maxCount=count;
                answer=arr[i];
            }

            i=j;
        }

        System.out.println(answer);
    }
}