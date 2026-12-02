public class MergeSort {

    // Counts key comparisons
    private long comparisons = 0;

    // Sorts the array from smallest to largest
    public void sort(int[] a) {
        comparisons = 0;

        if (a.length > 1) {
            int[] temp = new int[a.length];
            mergeSort(a, temp, 0, a.length - 1);
        }
    }

    // Divides the array into smaller sections
    private void mergeSort(int[] a, int[] temp, int left, int right) {

        if (left < right) {
            int mid = left + (right - left) / 2;

            mergeSort(a, temp, left, mid);
            mergeSort(a, temp, mid + 1, right);

            merge(a, temp, left, mid, right);
        }
    }

    // Combines the two sorted sections
    private void merge(int[] a, int[] temp,
                       int left, int mid, int right) {

        int i = left;
        int j = mid + 1;
        int k = left;

        // Compare numbers from both sections
        while (i <= mid && j <= right) {
            comparisons++;

            if (a[i] <= a[j]) {
                temp[k] = a[i];
                i++;
            } 
            else {
                temp[k] = a[j];
                j++;
            }
            k++;
        }

        // Copy any remaining numbers from the left section
        while (i <= mid) {
            temp[k] = a[i];
            i++;
            k++;
        }

        // Copy any remaining numbers from the right section
        while (j <= right) {
            temp[k] = a[j];
            j++;
            k++;
        }

        // Copy the merged numbers back into the original array
        for (int x = left; x <= right; x++) {
            a[x] = temp[x];
        }
    }

    // Returns the number of key comparisons
    public long getComparisons() {
        return comparisons;
    }
}
