public class ReverseString {
    public static void main(String[] args) {
        String original = "make install";
        String reversed = reverseString(original);
        System.out.println(reversed);
    }

    public static String reverseString(String str) {
        StringBuilder reversed = new StringBuilder();
        for (int i = str.length() - 1; i >= 0; i--) {
            reversed.append(str.charAt(i));
        }
        return reversed.toString();
    }
}