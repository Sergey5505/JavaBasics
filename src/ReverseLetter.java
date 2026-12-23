public class ReverseLetter {

    // Необходимо перевернуть порядок символов в строке, оставляя все небуквенные символы на своей позиции
    public void reverseLetter(String str) {
        char[] chars = str.toCharArray();
        int left = 0;
        int right = chars.length - 1;

        while (left < right) {
            if (!Character.isLetter(chars[left])) {
                left++;
                continue;
            }
            if (!Character.isLetter(chars[right])) {
                right--;
                continue;
            }
            char tmp = chars[left];
            chars[left] = chars[right];
            chars[right] = tmp;
            left++;
            right--;
        }
        System.out.println(new String(chars));
    }
}
