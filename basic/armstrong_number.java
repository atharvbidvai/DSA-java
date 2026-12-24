package basic;
public class armstrong_number {
    public static void main(String[] args) {
        int n=153;
        int original=n;
        int sum =0;
        int temp=n;
        int digit=0;
        int count=0;

        while(temp>0){
            temp/=10;
            count++;
        }
        while(n>0){
                digit = n % 10;
                sum += (int)Math.pow(digit,count);
                n=n/10;
                System.out.println(sum+"\t\t\t\t");
                
        }
         if(original == sum) {
            System.out.println("Armstrong Number");
        }
        else {
            System.out.println("Not Armstrong Number");
        }


    }
}

