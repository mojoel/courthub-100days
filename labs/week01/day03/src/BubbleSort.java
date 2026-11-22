import java.util.Arrays;

public class BubbleSort {
    public static int[] bubbleSort(int[] arr){
        if (arr == null)
            throw new NullPointerException("Array is null");
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return arr;
    }
    public static void main(String[] args) {
        int[] a = {5, 4, 3, 2, 1};   // 倒序
        bubbleSort(a);
        System.out.println(Arrays.toString(a));

        int[] b = {1, 2, 3, 4, 5};   // 已排序
        bubbleSort(b);
        System.out.println(Arrays.toString(b));

        int[] c = {7};               // 单元素
        bubbleSort(c);
        System.out.println(Arrays.toString(c));

        int[] d = {};                // 空数组
        bubbleSort(d);
        System.out.println(Arrays.toString(d));

        try {
            bubbleSort(null);        // null
        } catch (NullPointerException e) {
            System.out.println("捕获到异常：" + e.getMessage());
        }
    }
}


