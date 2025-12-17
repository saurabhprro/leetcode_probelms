class Solution {
    public int strStr(String haystack, String needle) {
        int hlen = haystack.length();
        int nlen = needle.length();

        if (nlen == 0) return 0;  // If needle is an empty string
        if (hlen < nlen) return -1;  // If haystack is shorter than needle

        for (int i = 0; i <= hlen - nlen; i++) {  // <= to check the last valid index
            int j = 0;
            while (j < nlen && haystack.charAt(i + j) == needle.charAt(j)) {
                j++;
            }
            if (j == nlen) {
                return i;  // Found the needle at index i
            }
        }
        return -1;  // Needle not found
    }
}