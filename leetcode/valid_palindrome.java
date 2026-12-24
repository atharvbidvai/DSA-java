package leetcode;
public class valid_palindrome {
    public boolean valid(String str){
        int left=0;
        int right = str.length()-1;
        while(left<right){
            if(!Character.isLetterOrDigit(str.charAt(left))){
                left++;
            }
            else if(!Character.isLetterOrDigit(str.charAt(right))){
                right--;
            }
            else{
                if(Character.toLowerCase(str.charAt(left))!=Character.toLowerCase(str.charAt(right))){
                        return false;   
                }
                left++;
                right--;
            }
            
        }
        return true;

    }

    void main() {
        valid_palindrome vp= new valid_palindrome();
        String str="A man";
        System.out.println(vp.valid(str));
    }
}
