import java.util.*;

class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> hs = new HashSet<>();
        HashSet<Integer> hs2 = new HashSet<>();

        // Add elements from nums1 to hs (HashSet)
        for (int num : nums1) {
            hs.add(num);
        }

        // Add common elements from nums2 to hs2 (intersection)
        for (int num : nums2) {
            if (hs.contains(num)) {
                hs2.add(num);
            }
        }

        // Convert HashSet to int[]
        int[] arr = new int[hs2.size()];
        int i = 0;
        for (int num : hs2) {
            arr[i++] = num; // Copy elements into the array
        }

        return arr;
    }
}
