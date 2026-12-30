package leetcode;

import java.util.LinkedHashMap;

public class K_distinct_str {



    public String kthDistinct(String[] arr, int k) {

        LinkedHashMap<String, Integer> map = new LinkedHashMap<>();

        // Step 1: Count frequency
        for (String str : arr) {
            map.put(str, map.getOrDefault(str, 0) + 1);
        }

        // Step 2: Find kth distinct string
        for (String str : map.keySet()) {

            if (map.get(str) == 1) {
                k--;

                if (k == 0) {
                    return str;
                }
            }
        }

        return "";
    }
    public static void main(String[] args) {
        K_distinct_str ks=new K_distinct_str();
        String[] arr={"a","b","c","d","a","b","f","c","d"};
        System.out.println("Answer:"+ks.kthDistinct(arr, 1));
    }
}

