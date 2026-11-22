public class ArrayStats {
    public static int getMax(int[] arr){
        if (arr == null){
            throw new NullPointerException("Array is null");
        }
        if (arr.length == 0) {
            throw new IllegalArgumentException("Array is empty");
        }
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }
    public static int getMin(int[] arr){
        if (arr == null){
            throw new NullPointerException("Array is null");
        }
        if (arr.length == 0) {
            throw new IllegalArgumentException("Array is empty");
        }
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }
    public static double getAverage(int[] arr){
        if (arr == null){
            throw new NullPointerException("Array is null");
        }
        if (arr.length == 0) {
            throw new IllegalArgumentException("Array is empty");
        }
        long sum = arr[0];
        for (int i = 1; i < arr.length; i++) {
            sum += arr[i];
        }
        return (double) sum/arr.length;
    }

    public static void main(String[] args){
        int[] a = {1, 2};
        int[] b = {-5, -3,-8};
        int[] c = {5};
        int[] d =new int[0];
        System.out.println(getMax(b));
        System.out.println(getMax(c));
        System.out.println(getMin(a));
        System.out.println(getAverage(c));
        System.out.println(getAverage(a));
        //System.out.println(getMax(null));
        System.out.println(getMax(d));

    }
}
