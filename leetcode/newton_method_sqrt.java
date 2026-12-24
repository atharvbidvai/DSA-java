package leetcode;
public class newton_method_sqrt {
    int sqrt(int x){
        long r = x;
    while(r * r > x){
        r = (r+x/r)/2;

    }
     return (int) r;
    }
    void main() {
        newton_method_sqrt nmsr=new newton_method_sqrt();
        int a = nmsr.sqrt(25);
        System.out.println(a);
    }
}
