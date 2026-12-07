package JavaProgram;

/*
 * Q: Find the common elements in two int arrays.
 *   Return them as a List<Integer>, each element only once,
 *   in the order they appear in the first array.
 *   Input:  {1, 2, 3, 4, 5}, {4, 5, 6, 7}
 *   Output: [4, 5]
 * Edge cases: no common, duplicates in both, empty array, negative numbers, null
 */


import java.util.*;

public class CommonElements {

    public List<Integer> find(int[] a, int[] b) {

        List<Integer> ans = new ArrayList<>();

        if (a == null || b == null) {
            return ans;
        }

        Set<Integer> set = new HashSet<>();
        for (int num : b) {
            set.add(num);
        }

        Set<Integer> added = new HashSet<>();

        for (int num : a) {

            if (set.contains(num) && added.add(num)) {
                ans.add(num);
            }
        }

        return ans;
    }

//    public List<Integer> find(int[] a, int[] b) {
//        if(a == null || b == null) return new ArrayList<>();
//        List<Integer> ans = new ArrayList<>();
//        for(int i = 0; i < a.length; i++) {
//            for(int j = 0; j < b.length; j++) {
//                if(a[i] == b[j]) {
//                    if(!ans.contains(b[j])) ans.add(b[j]);
//                }
//            }
//        }
//        return ans;
//    }

    public static void main(String[] args) {
        CommonElements commonElements = new CommonElements();

        System.out.println(commonElements.find(new int[]{1, 2, 3, 4, 5}, new int[]{4, 5, 6, 7}));   // [4, 5]
        System.out.println(commonElements.find(new int[]{1, 2, 3}, new int[]{4, 5, 6}));            // []
        System.out.println(commonElements.find(new int[]{1, 2, 2, 3}, new int[]{2, 2, 3, 3}));      // [2, 3]
        System.out.println(commonElements.find(new int[]{}, new int[]{1, 2}));                      // []
        System.out.println(commonElements.find(new int[]{5, 1, 3}, new int[]{3, 5}));               // [5, 3]
        System.out.println(commonElements.find(new int[]{7, 7, 7}, new int[]{7}));                  // [7]
        System.out.println(commonElements.find(new int[]{-1, 0, 2}, new int[]{0, -1}));             // [-1, 0]
        System.out.println(commonElements.find(new int[]{1, 2, 3}, new int[]{3, 2, 1}));            // [1, 2, 3]
        System.out.println(commonElements.find(null, new int[]{1}));                                // []
    }
}
