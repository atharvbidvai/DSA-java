package leetcode;
public class pow_of_num {
    void pow(double x, int n){
        double a=1;
        int power=n;
        if(power<0){
            x=1/x;
            power=-power;
        }
        while(power>0){
            a=a*x;
             power--;
        }
       
        System.out.println(a);
    }
    public static void main(String[] args) {
        pow_of_num p=new pow_of_num();
        p.pow(2, -2);
    }
}
