public class Reverse {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};

        int start = 0;
        int end =arr.length - 1;
        while (start < end) {
            int temp;
            temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            end--;
            start++;
        }
        for (int i = 0; i < 9; i++) {
            System.out.println(arr[i]);
        }
    }
}
