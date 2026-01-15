import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nhập số phần tử
        System.out.print("Nhập số phần tử: ");
        int n = sc.nextInt();

        int[] array = new int[n];

        // Nhập mảng
        for (int i = 0; i < n; i++) {
            System.out.print("Phần tử [" + i + "]: ");
            array[i] = sc.nextInt();
        }

        // Sắp xếp mảng
        Arrays.sort(array);
        System.out.println("Mảng sau khi sắp xếp: " + Arrays.toString(array));

        // Nhập giá trị cần tìm
        System.out.print("Nhập giá trị cần tìm: ");
        int value = sc.nextInt();

        // Gọi hàm tìm kiếm
        int result = BinarySearch.binarySearch(array, 0, array.length - 1, value);

        // In kết quả
        if (result != -1) {
            System.out.println("Tìm thấy " + value + " tại index = " + result);
        } else {
            System.out.println("Không tìm thấy " + value + " trong mảng");
        }
    }
}
