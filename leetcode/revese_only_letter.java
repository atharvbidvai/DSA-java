package leetcode;

public class revese_only_letter {
    String revese(String str){
        int n= str.length();
        int left=0;
        int right=n-1;
        char arr[]=str.toCharArray();

        while(left<right){
            if(!Character.isLetter(arr[left])){
                left++;
            }
            else if(!Character.isLetter(arr[right])){
                right--;

            }
            else{
                char temp=arr[left];
                arr[left]=arr[right];
                arr[right]=temp;

                left++;
                right--;
            }
        }
       return new String(arr);
    }
    public static void main(String[] args) {
        String str="a-bC-dEf-ghIj";
        revese_only_letter rl=new revese_only_letter();
        System.out.println(rl.revese(str));
        
    }
}
