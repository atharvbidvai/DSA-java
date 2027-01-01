package leetcode;

public class truncate_sentence {
    public String truncateSentence(String s, int k) {
     int spacecount=0;
     for(int i=0;i<s.length();i++){
        if(s.charAt(i)==' '){
            spacecount++;
            if(spacecount==k){
                return s.substring(0,i);
            }
        }
     }
     return s;
    }

    void main() {
        truncate_sentence ts=new truncate_sentence();
        String s="Hello how are you Contestant";
        System.out.println(ts.truncateSentence(s, 4));
    }
    
}
