public class BinarySearch {

    public static int binarySearch(int[] array, int left, int right, int value) {

        // Điều kiện dừng: không còn phần tử để tìm
        if (left > right) {
            return -1;
        }

        int middle = (left + right) / 2;

        // Nếu tìm thấy
        if (array[middle] == value) {
            return middle;
        }

        // Nếu value lớn hơn phần tử giữa → tìm bên phải
        if (value > array[middle]) {
            return binarySearch(array, middle + 1, right, value);
        }

        // Nếu value nhỏ hơn phần tử giữa → tìm bên trái
        return binarySearch(array, left, middle - 1, value);
    }
}
