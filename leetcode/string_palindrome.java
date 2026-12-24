package leetcode;
public class string_palindrome {
    
    public String longestPalindrome(String s) {
        int left =0;
        int right = s.length()-1;
        boolean palindrome = true;
        while (left<right){
            if(s.charAt(left)!=s.charAt(right)){
                palindrome = false;
                break;
            }
            left++;
            right--;
        }
        if(palindrome){
           return "palindrome";
        }
        else{
             return "Not palindrome";
        }
    
    }
    



public static void main(String[] args){
    string_palindrome obj = new string_palindrome();
    String result = obj.longestPalindrome("aba");
    System.out.println(result);
}

}
