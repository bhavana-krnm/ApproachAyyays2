public class MedianSortedArrays {
    public static void main(String[] args) {
        int[] a={1,3};
        int[] b={2};

        int i=0,j=0;
        int count=0;
        int m1=0,m2=0;
        int total=a.length+b.length;

        while(count<=total/2) {
            m1=m2;

            if(i<a.length && (j>=b.length || a[i]<b[j])) {
                m2=a[i];
                i++;
            }
            else {
                m2=b[j];
                j++;
            }

            count++;
        }

        if(total%2==0) {
            System.out.println((m1+m2)/2.0);
        }
        else {
            System.out.println(m2);
        }
    }
}