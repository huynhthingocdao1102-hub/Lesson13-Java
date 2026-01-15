public class LongestAscendingSubstring {

    public static String findLongest(String s) {

        String result = "";

        for (int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);

            // Nếu chưa có chữ nào
            if (result.length() == 0) {
                result = result + c;
            }
            // Nếu chữ mới lớn hơn chữ cuối đang có
            else if (c > result.charAt(result.length() - 1)) {
                result = result + c;
            }
        }
        return result;
    }
}
