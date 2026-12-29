package leetcode;

public class rotateString {

    public boolean rotateString(String s, String goal) {
        if(s.length()!=goal.length()){
            return false;
        }

        String newstr=s+s;
            return newstr.contains(goal);
              
    }
    void main() {
        String s="abcde";
        String goal="abcde";
        System.out.println(rotateString(s, goal));
    }
}
    
