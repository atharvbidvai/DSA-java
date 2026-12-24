package leetcode;
public class sumof_num {
    int s1=0;
    
    public void sum(int n){
        
        if(n==0){
             System.out.println("Sum of  is : "+s1);
             return ; 
        }
           s1+=n;
    sum(n-1);
    }
    public static void main(String[] args) {
        sumof_num s=new sumof_num();
        s.sum(10);
        
    }
}
