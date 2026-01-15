import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Nhập chuỗi
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        // Gọi hàm xử lý
        String result = LongestAscendingSubstring.findLongest(input);

        // In kết quả
        System.out.println(result);
    }
}
