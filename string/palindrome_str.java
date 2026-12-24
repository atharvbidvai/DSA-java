package string;
class Palindrome_str{
    void f(String s,int i){
        int r=s.length();

      if(i>=r/2){
        System.out.println("String is palindrome");
        return;
      }
      if(s.charAt(i)!=s.charAt(r - i - 1)){
        System.out.println("String is not palindrome");
            return ;
      }
      f(s, i+1);
    }
    public static void main(String[] args) {
        
    
        Palindrome_str pdm=new Palindrome_str();
        String s="madam";
        pdm.f(s,0);
    }
}