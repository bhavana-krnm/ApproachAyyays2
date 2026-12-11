public class MinimumDistance {
    public static void main(String[] args) {
        int[] arr={3,5,4,2,6,5,6,6,5,4,8};
        int x=5,y=6;
        int a=-1,b=-1,min=Integer.MAX_VALUE;

        for(int i=0;i<arr.length;i++) {
            if(arr[i]==x) {
                a=i;
            }
            if(arr[i]==y) {
                b=i;
            }
            if(a!=-1 && b!=-1) {
                int d=a-b;
                if(d<0) {
                    d=-d;
                }
                if(d<min) {
                    min=d;
                }
            }
        }

        System.out.println(min);
    }
}