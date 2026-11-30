class Solution {
    public String minWindow(String s, String t) {
        int n = s.length();
        int m = t.length();

        Map<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < m; i++) {
            char ch = t.charAt(i);
            map.putIfAbsent(ch, 0);
            map.put(ch, map.get(ch) + 1);
        }

        int left = 0, right = 0, matched = 0, startIndex = 0, maxLength = Integer.MAX_VALUE,
            currLength = 0;

        while (right < n) {
            char rightChar = s.charAt(right);
            if (map.containsKey(rightChar)) {
                if (map.get(rightChar) > 0) {
                    matched++;
                }
                map.put(rightChar, map.get(rightChar) - 1);
            }

            while (matched == m) {
                char leftChar = s.charAt(left);
                currLength = right - left + 1;
                if (maxLength > currLength) {
                    maxLength = currLength;
                    startIndex = left;
                }

                if (map.containsKey(leftChar)) {
                    map.put(leftChar, map.get(leftChar) + 1);

                    if (map.get(leftChar) > 0) {
                        matched--;
                    }
                }
                left++;
            }
            right++;
        }

        return maxLength == Integer.MAX_VALUE ? ""
                                              : s.substring(startIndex, startIndex + maxLength);
    }
}
