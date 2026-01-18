import java.util.Arrays;

public class Main {

    public static void radixSort(int[] arr) {
        // Getting maximum number
        int max = Arrays.stream(arr).max().getAsInt();

        // Sorting through each digit
        for (int exp = 1; max / exp > 0; exp *= 10) {
            sort(arr, exp);
        }
    }

    private static void sort(int[] arr, int exp) {
        int l = arr.length;
        int[] newarr = new int[l];
        int[] count = new int[10];

        // Storing occurrences
        for (int i : arr) {
            count[(i / exp) % 10]++;
        }

        // Updating to actual position
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        // Populating newarr
        for (int i = l - 1; i >= 0; i--) {
            int digit = (arr[i] / exp) % 10;
            newarr[count[digit] - 1] = arr[i];
            count[digit]--;
        }

        // Copies newarr to arr to contain the sorted numbers
        System.arraycopy(newarr, 0, arr, 0, l);
    }

    public static void main(String[] args) {
        int[] arr = {783, 99, 472, 182, 264, 543, 356, 295, 692, 491, 94};

        System.out.println(Arrays.toString(arr));

        radixSort(arr);

        System.out.println(Arrays.toString(arr));
    }
}