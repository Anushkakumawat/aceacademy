

import java.util.Arrays;

public class StringNumberProcessor {
    

    String inputString;
    int inputNumber;

    StringNumberProcessor(String str) {
        this.inputString = str;
    }

    StringNumberProcessor(int number) {
        this.inputNumber = number;
    }

    public static String convertNumberToWords(int number, String[] digits, String[] tens, String[] scales) {
        int scaleIndex = 0;
        String result = "";
        while (number > 0) {
            int chunk = number % 1000;
            String part = convertThreeDigits(chunk, digits, tens);

            if (!part.isEmpty()) {
                if (!scales[scaleIndex].isEmpty())
                    part += " " + scales[scaleIndex];
                if (!result.isEmpty())
                    result = part + " " + result;
                else
                    result = part;
            }
            scaleIndex++;
            number /= 1000;
        }
        return result;
    }

    public static String convertThreeDigits(int n, String[] digits, String[] tens) {
        String result = "";
        int i = 0;
        if (n % 100 < 20 && n % 100 > 0) {
            result += digits[n % 100];
            i = 2;
            n /= 100;
        }
        while (n > 0) {
            int digit = n % 10;
            if (i == 2 && digit != 0)
                result = digits[digit] + " Hundred " + result;
            else if (i == 1 && digit != 0)
                result = tens[digit] + " " + result;
            else if (i < 1 && digit != 0)
                result = digits[digit] + result;
            i++;
            n /= 10;
        }
        return result;
    }

    public String numberToWords() {
        String[] digits = {
                "", "One", "Two", "Three", "Four",
                "Five", "Six", "Seven", "Eight", "Nine",
                "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen",
                "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"
        };
        String[] tens = {
                "0", "0", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy",
                "Eighty", "Ninety", "One Hundred"
        };
        String[] scales = { "", "Thousand", "Million", "Billion" };

        if (inputNumber == 0)
            return "Zero";
        return convertNumberToWords(inputNumber, digits, tens, scales);
    }

    public int countUniquePalindromes() {
        int n = inputString.length();
        int count = 0;
        String[] palindromeList = new String[1000];
        for (int i = 0; i < n; i++) {
            count = findPalindrome(i, i, inputString, palindromeList, count);
            count = findPalindrome(i, i + 1, inputString, palindromeList, count);
        }
        return count;
    }

    public static int findPalindrome(int left, int right, String s, String[] arr, int count) {
        int n = s.length();
        while (left >= 0 && right < n && s.charAt(left) == s.charAt(right)) {
            if (right - left + 1 > 1) {
                String substring = "";
                for (int i = left; i <= right; i++) {
                    substring += s.charAt(i);
                }
                boolean found = false;
                for (int i = 0; i < count; i++) {
                    if (substring.equals(arr[i])) {
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    arr[count] = substring;
                    count++;
                }
            }
            left--;
            right++;
        }
        return count;
    }

    public String encodeCharacterFrequency() {
        int n = inputString.length();
        int count = 1;
        String encoded = "";
        for (int i = 1; i < n; i++) {
            if (inputString.charAt(i) == inputString.charAt(i - 1)) {
                count++;
            } else {
                encoded = encoded + inputString.charAt(i - 1);
                encoded += count;
                count = 1;
            }
        }
        encoded = encoded + inputString.charAt(n - 1);
        encoded += count;
        return encoded;
    }

    public String expandCharacters() {
        int n = inputString.length();
        String expanded = "";

        for (int i = 0; i < n; ) {
            char ch = inputString.charAt(i);
            i++;

            if (i >= n || !Character.isDigit(inputString.charAt(i))) return "invalid input";

            String numStr = "";
            while (i < n && Character.isDigit(inputString.charAt(i))) {
                numStr += inputString.charAt(i);
                i++;
            }
            int count = Integer.parseInt(numStr);

            while (count-- > 0) expanded += ch;
        }
        return expanded;
    }

    public int countConsonants() {
        int n = inputString.length();
        int count = 0;
        for (int i = 0; i < n; i++) {
            char ch = (inputString.charAt(i));
            if (ch >= 'A' && ch <= 'Z') {
                ch = (char) (ch - 'A' + 'a');
            }
            if (ch >= 'a' && ch <= 'z' && ch != 'a' && ch != 'e' && ch != 'i' && ch != 'o' && ch != 'u') {
                count++;
            }
        }
        return count;
    }

    public String convertSnakeToCamel() {
        int n = inputString.length();
        String result = "";
        for (int i = 0; i < n; i++) {
            if (inputString.charAt(i) == '_')
                continue;
            if (i > 0 && inputString.charAt(i - 1) == '_') {
                char ch = inputString.charAt(i);
                result += (char) (ch - 'a' + 'A');
            } else {
                result += inputString.charAt(i);
            }
        }
        this.inputString=result;
        return result;
    }

    public boolean isPrimeNumber() {
        int n = inputNumber;
        if (n <= 1)
            return false;
        for (int i = 2; i < n; i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }

    public int convertBinaryToDecimal() {
        int n = inputString.length();
        int digit, decimal = 0, power = 1;
        for (int i = n - 1; i >= 0; i--) {
            digit = inputString.charAt(i) - '0';
            if (digit != 1 && digit != 0) {
                return -1;
            }
            decimal += digit * power;
            power *= 2;
        }
        return decimal;
    }

    public int fibonacci() {
        int n = inputNumber;
        int c = 0;
        int a = 0, b = 1;
        if (n <= 1)
            return n;
        for (int i = 0; i < n - 1; i++) {
            c = a + b;
            a = b;
            b = c;
        }
        return c;
    }

    public int longestUniqueSubstring() {
        String s = inputString;
        int[] lastIndex = new int[256];
        Arrays.fill(lastIndex, -1);
        int n = s.length();
        int left = 0, right = 0, maxLen = 0;
        while (right < n) {
            int idx = s.charAt(right);
            if (lastIndex[idx] >= left) {
                left = lastIndex[idx] + 1;
            }
            lastIndex[idx] = right;
            maxLen = Math.max(maxLen, right - left + 1);
            right++;
        }
        return maxLen;
    }
}


