package Assignment1;
import java.util.Arrays;

/**
 * @filename - StringManipulator.java
 * @description - This will perform all string operations
 * @author - Anushka Kumawat
 */

public class StringManipulator {
    String text;

    StringManipulator(String text) {
        this.text = text;
    }

    String append(String additionalText) {
        this.text += additionalText;
        return text;
    }

    int countWords() {
        int wordCount = 1;
        int length = this.text.length();
        for (int i = 0; i < length - 1; i++) {
            if (this.text.charAt(i) == ' ' && this.text.charAt(i + 1) != ' ') {
                wordCount++;
            }
        }
        return wordCount;
    }

    String replace(String target, String replacement) {
        int textLength = this.text.length();
        int targetLength = target.length();
        String result = "";
        int j;

        for (int i = 0; i < textLength; i++) {
            boolean matchFound = false;
            int tempIndex = i;
            j = 0;

            while (tempIndex < textLength && j < targetLength && this.text.charAt(tempIndex) == target.charAt(j)) {
                j++;
                tempIndex++;
            }

            if (j == targetLength)
                matchFound = true;

            if (matchFound) {
                result += replacement;
                i = tempIndex - 1;
            } else {
                result += this.text.charAt(i);
            }
        }
        return result;
    }

    boolean isPalindrome() {
        int left = 0, right = this.text.length() - 1;
        while (left < right) {
            if (this.text.charAt(left) == this.text.charAt(right)) {
                left++;
                right--;
            } else {
                return false;
            }
        }
        return true;
    }

    String splice(int startIndex, int lengthToRemove) {
        int length = this.text.length();
        String result = "";
        int removedCount = 0;
        if (startIndex >= length)
            return "startIndex is greater than length";
        if (startIndex < 0)
            return "startIndex is less than 0";
        if (lengthToRemove < 0 && lengthToRemove > length)
            return "length is valid";
        for (int i = 0; i < length; i++) {
            if (removedCount < lengthToRemove && i == startIndex + removedCount) {
                removedCount++;
            } else {
                result += this.text.charAt(i);
            }
        }
        return result;
    }

    String[] split(String delimiter) {
        int length = this.text.length();
        String currentSegment = "";
        int delimiterCount = 0;

        for (int i = 0; i < length; i++) {
            if (this.text.charAt(i) == delimiter.charAt(0))
                delimiterCount++;
        }

        String[] segments = new String[delimiterCount + 1];
        int segmentIndex = 0;

        for (int i = 0; i < length; i++) {
            if (this.text.charAt(i) == delimiter.charAt(0)) {
                segments[segmentIndex] = currentSegment;
                segmentIndex++;
                currentSegment = "";
            } else {
                currentSegment += this.text.charAt(i);
            }
        }

        segments[segmentIndex] = currentSegment;
        return segments;
    }

    void maxRepeat() {
        int[] frequency = new int[26];
        Arrays.fill(frequency, 0);
        int textLength = this.text.length();
        int maxFrequency = 0;
        char mostFrequentChar = ' ';

        for (int i = 0; i < textLength; i++) {
            char ch = this.text.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                frequency[ch - 'a']++;
            }
        }

        for (int i = 0; i < 26; i++) {
            if (frequency[i] > maxFrequency) {
                maxFrequency = frequency[i];
                mostFrequentChar = (char) (i + 'a');
            }
        }

        System.out.println(mostFrequentChar + " " + maxFrequency);
    }

    String merge(String s, int left, int mid, int right) {
        String merged = "";
        int i = left;
        int j = mid + 1;

        while (i <= mid && j <= right) {
            if (s.charAt(i) <= s.charAt(j)) {
                merged += s.charAt(i++);
            } else {
                merged += s.charAt(j++);
            }
        }

        while (i <= mid)
            merged += s.charAt(i++);
        while (j <= right)
            merged += s.charAt(j++);

        String leftPart = s.substring(0, left);
        String rightPart = s.substring(right + 1);
        return leftPart + merged + rightPart;
    }

    String divide(String s, int left, int right) {
        if (left >= right)
            return s;
        int mid = left + (right - left) / 2;
        s = divide(s, left, mid);
        s = divide(s, mid + 1, right);
        s = merge(s, left, mid, right);
        return s;
    }

    void sort() {
        int length = this.text.length();
        this.text = divide(this.text, 0, length - 1);
        for (int i = 0; i < length; i++) {
            System.out.print(this.text.charAt(i));
        }
        System.out.println();
    }

    String shift(int shiftAmount) {
        int length = this.text.length();
        shiftAmount = shiftAmount % length;
        String result = "";

        for (int i = length - shiftAmount; i < length; i++)
            result += this.text.charAt(i);
        for (int i = 0; i < length - shiftAmount; i++)
            result += this.text.charAt(i);

        this.text = result;
        return this.text;
    }

    String reverse() {
        int length = this.text.length() - 1;
        String reverseString = "";

        for (int i = length; i >= 0; i--) {
            reverseString += this.text.charAt(i);
        }
        this.text = reverseString;

        return this.text;
    }
}
