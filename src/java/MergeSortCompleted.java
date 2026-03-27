public class MergeSortCompleted {
  public static void main(String[] args) {
    int[] arr = {38, 27, 43, 3, 9, 82, 10};
    mergeSort(arr, 0, arr.length - 1);
    System.out.println("Sorted array: " + java.util.Arrays.toString(arr));
  }

  private static void mergeSort(int[] arr, int i, int i1) {
    if (i < i1) {
      int mid = (i + i1) / 2;
      mergeSort(arr, i, mid);
      mergeSort(arr, mid + 1, i1);
      merge(arr, i, mid, i1);
    }
  }

  private static void merge(int[] arr, int left, int mid, int right) {
    int n1 = mid - left + 1;
    int n2 = right - mid;

    int[] L = new int[n1];
    int[] R = new int[n2];

    System.arraycopy(arr, left, L, 0, n1);
    System.arraycopy(arr, mid + 1, R, 0, n2);

    int i = 0, j = 0, k = left;

    while (i < n1 && j < n2) {
      if (L[i] <= R[j]) {
        arr[k++] = L[i++];
      } else {
        arr[k++] = R[j++];
      }
    }

    while (i < n1) {
      arr[k++] = L[i++];
    }

    while (j < n2) {
      arr[k++] = R[j++];
    }
  }
}
