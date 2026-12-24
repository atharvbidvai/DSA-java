package array;
public class number_counter {
    public static void main(String[] args) {
        int n=1212121;
        System.out.println(n);
        int count =0;
        int original =n;
       int rev=0;
        int digit=0;
        while(n>0){
                digit = n % 10;
                count++;
                rev=rev*10+digit;
                n=n/10;
                System.out.print(digit);
                
        }
        if(rev==original){
            System.out.println("true");
        }
        else{
            System.out.println("false");
        }
        
   
        System.out.println("\nCount is: "+count);

    }
}
