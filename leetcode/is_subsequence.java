package leetcode;

public class is_subsequence {
    public boolean subsequence(String s, String t){
        int i=0 , j=0;
        while(i<s.length() && j<t.length()){
            if(s.charAt(i)==t.charAt(j)){
                i++;
            }
            j++;
        }

        return i==s.length();
    }
    public static void main(String[] args) {
        is_subsequence s=new is_subsequence();
        String str="abc";
        String t="ahbpcsd";
      System.out.println(s.subsequence(str, t));
    }
}
