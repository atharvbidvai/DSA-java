package basic;
import java.util.HashMap;

public class hashmap {
    void main() {
    int[] n={1,3,3,3,4,5,6,1,2,2,3,6,6};
    String[] s={"a","c","c","b","a","a","b","d","h"};
    



HashMap<Integer ,Integer> ha= new HashMap<>();

    for(int i=0;i<n.length;i++){
        ha.put(n[i], ha.getOrDefault(n[i], 0) + 1);
    }

    HashMap<String ,Integer> hb= new HashMap<>();
     for(int i=0;i<s.length;i++){
        hb.put(s[i], hb.getOrDefault(s[i], 0) + 1);
    }

System.out.println(ha);
System.out.println(hb);
    }
}
