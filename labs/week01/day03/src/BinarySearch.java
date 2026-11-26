public class BinarySearch {
    public static int binarySearch(int[] arr, int target){
        if(arr == null){
            return -1;
        }
        int left = 0;
        int right = arr.length - 1;
        while (left <= right){
            int mid = left + (right-left) / 2;
            if (target == arr[mid]){
                return mid;
            }
            else if (target < arr[mid]){
                right = mid - 1;
            }
            else if (target > arr[mid]){
                left = mid + 1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9};
        System.out.println(binarySearch(arr, 7));        // 预测：?
        System.out.println(binarySearch(arr, 4));        // 预测：?
        System.out.println(binarySearch(arr, 1));        // 第一个元素
        System.out.println(binarySearch(arr, 9));        // 最后一个元素
        System.out.println(binarySearch(new int[]{5}, 5)); // 单元素
        System.out.println(binarySearch(new int[]{}, 3));  // 空数组
    }
}
