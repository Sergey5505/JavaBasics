public class ReverseLetter {

    // Необходимо перевернуть порядок символов в строке, оставляя все небуквенные символы на своей позиции
    public void reverseLetter(String str) {
        if (str == null) {
            return;
        }
        char[] chars = str.toCharArray();
        int left = 0;
        int right = chars.length - 1;

        while (left < right) {
            if (!Character.isLetter(chars[left])) {
                left++;
            } else if (!Character.isLetter(chars[right])) {
                right--;
            } else {
                char tmp = chars[left];
                chars[left] = chars[right];
                chars[right] = tmp;
                left++;
                right--;
            }
        }
        System.out.println(String.valueOf(chars));
    }
}
