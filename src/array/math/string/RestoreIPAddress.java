package array.math.string;

import java.util.ArrayList;
import java.util.List;

/*
LeetCode 93. Restore IP Addresses

A valid IP address consists of exactly four integers separated by single dots.
Each integer is between 0 and 255 (inclusive) and cannot have leading zeros.

For example, "0.1.2.201" and "192.168.1.1" are valid IP addresses,
but "0.011.255.245", "192.168.1.312" and "192.168@1.1" are invalid IP addresses.
Given a string s containing only digits, return all possible valid IP addresses
that can be formed by inserting dots into s.
You are not allowed to reorder or remove any digits in s.
You may return the valid IP addresses in any order.

Example 1:

Input: s = "25525511135"
Output: ["255.255.11.135","255.255.111.35"]

Example 2:

Input: s = "0000"
Output: ["0.0.0.0"]

Example 3:

Input: s = "101023"
Output: ["1.0.10.23","1.0.102.3","10.1.0.23","10.10.2.3","101.0.2.3"]
* */

public class RestoreIPAddress {
    final int MIN_LIMIT = 0;
    final int MAX_LIMIT = 255;

    // incorrect approach
    /*
    public static List<String> restoreIpAddresses(String s) {
        int minSize = 4;
        int maxSize = 12;
        List<String> validIpAddresses = new ArrayList<>();
        StringBuilder ipAddress = new StringBuilder();
        char[] digits = s.toCharArray();
        int length = digits.length;
        if(length == minSize) {
            for(char digit: digits){
                ipAddress.append(digit).append(".");
            }
            ipAddress.deleteCharAt(ipAddress.length()-1);
            validIpAddresses.add(ipAddress.toString());
        } else if(length == maxSize) {
            for(int i = 0; i < length; i++){
                if(i > 0 && i%3 == 0)
                    ipAddress.append(".").append(digits[i]);
                else
                    ipAddress.append(digits[i]);
            }
            validIpAddresses.add(ipAddress.toString());
        } else {
            StringBuilder[] tokens = new StringBuilder[4];
            boolean[] visited = new boolean[length];
            int visitIndex = 0;
            int tokenIndex = 0;
            for(int i = 0; i < length; i++){
                if(i%3 == 0){
                    if(digits[i] == '2'){
                        StringBuilder token = new StringBuilder();
                        token.append(digits[i]).append(digits[i+1]).append(digits[i+2]);
                        int numericToken = Integer.parseInt(token.toString());
                        if(numericToken < 256){
                            tokens[tokenIndex] = token;
                            for(int j = 0; j < 2; j++){
                                visited[visitIndex] = true;
                                visitIndex++;
                            }
                        }else{
                            token.deleteCharAt(2);
                            tokens[tokenIndex] = token;
                            visited[visitIndex] = true;
                            visited[visitIndex + 1] = true;
                        }
                        tokenIndex++;
                    }else{

                    }
                }
            }

        }
        return validIpAddresses;
    }
    */

    public static List<String> restoreIpAddresses(String s) {
        List<String> validIpAddresses = new ArrayList<>();
        // An IP address length must be between 4 and 12 characters
        if (s == null || s.length() < 4 || s.length() > 12) {
            return validIpAddresses;
        }
        backtrack(s, 0, new ArrayList<>(), validIpAddresses);
        return validIpAddresses;
    }

    private static void backtrack(String s, int startIndex, List<String> currentSegments, List<String> result) {
        // Base case: if we have 4 segments and we've consumed the entire string
        if (currentSegments.size() == 4) {
            if (startIndex == s.length()) {
                result.add(String.join(".", currentSegments));
            }
            return;
        }

        // Pruning: if remaining characters are too few or too many for the remaining segments
        int remainingSegments = 4 - currentSegments.size();
        int remainingChars = s.length() - startIndex;
        if (remainingChars < remainingSegments || remainingChars > remainingSegments * 3) {
            return;
        }

        // Try taking 1, 2, or 3 digits for the current segment
        for (int i = 1; i <= 3 && startIndex + i <= s.length(); i++) {
            String segment = s.substring(startIndex, startIndex + i);

            // Check validity:
            // 1. No leading zeros for segments with length > 1 (e.g., "05" is invalid, "0" is valid)
            // 2. Numerical value must be <= 255
            if (isValidSegment(segment)) {
                currentSegments.add(segment);
                backtrack(s, startIndex + i, currentSegments, result);
                currentSegments.remove(currentSegments.size() - 1); // backtrack
            }
        }
    }

    private void restoreIpAddressesHelper(String s, int index, int count,
                                          StringBuilder sb, List<String> result) {
        // Base cases
        if (index == s.length() && count == 3) {
            result.add(sb.toString());
            return;
        }
        if (count > 3) return;

        for (int i = index; i < s.length(); i++) {
            String part = s.substring(index, i + 1);

            if (part.length() == 0 || part.length() > 1 && part.charAt(0) == '0' ||
                    Integer.valueOf(part) > 255) break; // No point of exploring more, so break from the loop

            int len = sb.length();
            // Choose
            sb.append(part);

            // Explore
            if (i + 1 == s.length())
                restoreIpAddressesHelper(s, i + 1, count, sb, result);
            else {
                sb.append("."); // Add . in each time, except the last part
                restoreIpAddressesHelper(s, i + 1, count + 1, sb, result);
            }
            // Unchoose
            sb.setLength(len);
        }
    }

    static boolean isValidSegment(String segment){
        if(segment.length() > 1 && segment.startsWith("0")){
            return false;
        }
        int value = Integer.parseInt(segment);
        return value >= 0 && value < 256;
    }

    public static List<String> restoreIpAddresses_Iterative(String s) {
        List<String> validIpAddresses = new ArrayList<>();
        int n = s.length();

        // IP address length bounds
        if (n < 4 || n > 12) {
            return validIpAddresses;
        }

        // Place 3 dots at indices i, j, k
        // i ranges through the length of the first segment (1 to 3)
        for (int i = 1; i < 4 && i < n - 2; i++) {
            // j ranges through the length of the second segment (1 to 3)
            for (int j = 1; j < 4 && i + j < n - 1; j++) {
                // k ranges through the length of the third segment (1 to 3)
                for (int k = 1; k < 4 && i + j + k < n; k++) {

                    int len1 = i;
                    int len2 = j;
                    int len3 = k;
                    int len4 = n - (i + j + k);

                    // The 4th segment length must also be between 1 and 3
                    if (len4 > 3) continue;

                    String s1 = s.substring(0, i);
                    String s2 = s.substring(i, i + j);
                    String s3 = s.substring(i + j, i + j + k);
                    String s4 = s.substring(i + j + k);

                    if (isValidSegment(s1) && isValidSegment(s2) && isValidSegment(s3) && isValidSegment(s4)) {
                        validIpAddresses.add(s1 + "." + s2 + "." + s3 + "." + s4);
                    }
                }
            }
        }
        return validIpAddresses;
    }

    public static void main(String[] args) {

        String ip = "255255111235";
        List<String> validIpAddresses = restoreIpAddresses(ip);

        for(String address: validIpAddresses){
            System.out.println(address);
        }

        ip = "0000";
        validIpAddresses = restoreIpAddresses(ip);

        for(String address: validIpAddresses){
            System.out.println(address);
        }

        String s = "1482725327";
        List<String> validIps = restoreIpAddresses_Iterative(s);
        validIps.forEach(System.out::println);
    }
}
