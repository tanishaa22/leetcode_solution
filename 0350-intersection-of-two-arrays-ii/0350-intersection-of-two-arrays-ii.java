import java.util.Arrays;

class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        int ans[] = new int[Math.min(nums1.length, nums2.length)];
        boolean used[] = new boolean[nums2.length];
        int k = 0;

        for (int i = 0; i < nums1.length; i++) {
            for (int j = 0; j < nums2.length; j++) {
                if (nums1[i] == nums2[j] && !used[j]) {
                    ans[k] = nums1[i];
                    k++;
                    used[j] = true;
                    break;
                }
            }
        }

        int r[] = new int[k];

        for (int i = 0; i < k; i++) {
            r[i] = ans[i];
        }

        return r;
    }
}