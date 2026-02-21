package test;

public class ReverseStringPreserveSpecial {
    public static void main(String[] args) {
        String input = "A$B#CD&E";
        String result = reverseStringPreserveSpecial(input);
        System.out.println("Reversed String: " + result); // Output: "C$B#A"
    }

    public static String reverseStringPreserveSpecial(String str) {
        char[] arr = str.toCharArray();
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            // Skip special characters on the left
            if (!Character.isLetter(arr[left])) {
                left++;
            }
            // Skip special characters on the right
            else if (!Character.isLetter(arr[right])) {
                right--;
            }
            // Swap alphabetic characters
            else {
                char temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
        }

        return new String(arr);
    }
}