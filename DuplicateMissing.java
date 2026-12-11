public class DuplicateMissing {
    public static void main(String[] args) {
        int[] arr={1,2,2,4,5};
        int duplicate=0;
        int missing=0;

        for(int i=1;i<=arr.length;i++) {
            int count=0;

            for(int j=0;j<arr.length;j++) {
                if(arr[j]==i) {
                    count++;
                }
            }

            if(count==2) {
                duplicate=i;
            }
            if(count==0) {
                missing=i;
            }
        }

        System.out.println("Duplicate: "+duplicate);
        System.out.println("Missing: "+missing);
    }
}