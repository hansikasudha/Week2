public class ArrayOps {
    public static void main(Strings[] args){
        int[] a = {10, 20, 30, 40, 0} ;
        int n = 4;
        system.out.println("a[2] = " + a[2]);
        for (int i = 0; i < n; i++)
        if (a[i] == 40) System.out.println("40 at index " + i);
        for (int i = n; i > 1; i--)
            a[i] = a[i - 1];
            a[1] = 25; n++;
        System.out.println(java.util.Arrays.toString(a));
        for (int i = 1; i < n - 1; i++)
            a[i] = a[i + 1];
            n--;
       System.out.println(java.util.Arrays.toString(
       java.util.Arrays.copyOf(a, n)));
    }
}