public class LongestAscendingSubstring {

    public static String findLongest(String s) {
        String current = "";
        String longest = "";

        for (int i = 0; i < s.length(); i++) {

            // Ký tự đầu tiên
            if (i == 0) {
                current += s.charAt(i);
            }
            // Nếu ký tự sau >= ký tự trước → nối tiếp
            else if (s.charAt(i) >= s.charAt(i - 1)) {
                current += s.charAt(i);
            }
            // Ngược lại → bắt đầu chuỗi mới
            else {
                current = "" + s.charAt(i);
            }

            // Cập nhật chuỗi dài nhất
            if (current.length() > longest.length()) {
                longest = current;
            }
        }

        return longest;
    }
}
