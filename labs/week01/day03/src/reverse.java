import java.util.Arrays;

public class reverse {
    public static int [] getReverse(int [] arr){
        if(arr == null){
            throw new NullPointerException("Array is null");
        }
        int left = 0;
        int right = arr.length - 1;
        while(left < right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        return arr;
    }
    public static void main(String[] args) {
        int [] a = {1,2,3,4,5};
        int [] b = {1,2,3,4};
        int [] c = {1};
        int [] d = new int[0];
        System.out.println(Arrays.toString(getReverse(a)));
        System.out.println(Arrays.toString(getReverse(b)));
        System.out.println(Arrays.toString(getReverse(c)));
        System.out.println(Arrays.toString(getReverse(d)));
        System.out.println(Arrays.toString(getReverse(null)));

    }
}
