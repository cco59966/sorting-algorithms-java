class SelectionSort {
    private static long swapCount = 0;

    public static long getSwapCount() {
        return swapCount;
    }

    public static void setSwapCount(int _swapCount) {
        swapCount = _swapCount;
    }

    public static void sortAscending(final int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minElementIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                swapCount++;
                if (arr[minElementIndex] > arr[j]) {                   
                    minElementIndex = j;
                }
            }

            swapCount++;
            if (minElementIndex != i) {
                int temp = arr[i];
                arr[i] = arr[minElementIndex];
                arr[minElementIndex] = temp;
            }
        }
    }
}