package basic;
import java.util.Scanner;

public class pattern {
    public static void main(String[] args) {

         
         int n = 6;
       //#n x n pattern
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                System.out.print("*");
            }
            System.out.println("");
        }
//for space between two pointers
System.out.println("");
System.out.println("");

       //nested pattern
         for(int i = 0; i<n; i++){
            for(int j=0; j <=i; j++){
                System.out.print("*");
            }
            System.out.println("");
        } 
        
//for space between two pointers
System.out.println("");
System.out.println("");

        //nested Pattern with numbers 
       for(int i = 1; i<=n; i++){
            for(int j= 1; j <= i; j++){
                System.out.print(j);
            }
            System.out.println("");
        }
           
//for space between two pointers
System.out.println("");
System.out.println("");

        //nested pattern with n to 1 minus at each step  
        for(int i = 1; i<=n; i++){
            for(int j=0; j <n-i+1; j++){
                System.out.print("*");
            }
            System.out.println("");
        }

//for space between two pointers
System.out.println("");
System.out.println("");

        //draw pyramid 
        for(int i = 0; i<n; i++){
            //space 
            for(int j=0; j<n-i-1; j++){
                System.out.print(" ");     
            }
            //star
            for(int j=0 ; j<2*i+1; j++){
                    System.out.print("*");
            }
            //space
            for(int j=0; j<n-i-1; j++){
                System.out.print(" ");
            }
        
        
            System.out.println("");
        }

//for space between two pointers
System.out.println("");
System.out.println("");

       //inverted pyramid
        for(int i = 0; i<n; i++){
            //space 
            for(int j=0; j<i; j++){
                System.out.print(" ");     
            }
            //star
            for(int j=0 ; j<2*n-(2*i+1); j++){
                    System.out.print("*");
            }
            //space
            for(int j=0; j<i; j++){
                System.out.print(" ");
            }
        
        
            System.out.println("");
        }
     

//for space between two pointers
System.out.println("");
System.out.println("");

       //number ,space,numbers 
        int space = 2* (n-1);
        for(int i =1; i<=n; i++){
           
            //numbers 
            for(int j=1; j<=i; j++){
                System.out.print(j);
            }

            // space 
            for(int j=1; j<=space; j++){
                System.out.print(" ");
            }

            //numbers
            for(int j=i; j>=1 ; j--){
                System.out.print(j);
            }

            System.out.println("");
            space -= 2;
        }
        
//for space between two pointers
System.out.println("");
System.out.println("");

       int num =1;
       for(int i = 0; i<=n; i++){
            for(char ch='A'; ch<'A'+(n-i-1); ch++){
                System.out.print(ch);
                num=num+1;
                }
                System.out.println("");
            }


//for space between two pointers
System.out.println("");


          for(int i = 0; i<=n; i++){
                char ch = (char) ('A' + i);
            for(int j=0; j<=i; j++){
                System.out.print(ch);
                
                }
                System.out.println("");
            
        }
        
//for space between two pointers
System.out.println("");
System.out.println("");

        for(int i = 0; i<n; i++){
            //spaces 
            for(int j=0; j<(n-i-1); j++){
                    System.out.print(" ");
                }
            int breakpoint = (2*i+1) / 2;
            char ch = 'A';
            //alphabets 
             for(int j=1; j<=2 * i + 1; j++){
                System.out.print(ch);
                if(j<=breakpoint){
                    ch++;
                }
                else
                {
                    ch--;
                }
                    
                }

            //spaces 
             for(int j=0; j<(n-i-1); j++){
                System.out.print(" ");
                }

                System.out.println("");
            
        }
   
//for space between two pointers
System.out.println("");
System.out.println("");

        int h=5;
     //upper pyramid    
    for(int i=1; i<=h;i++){
        //space
        for(int j=1;j<=h-i;j++){
        System.out.print("   ");
        }

        //print
        for(int j=1;j<=2*i-1;j++){
        System.out.print(" * ");
 
        }
        
        //space
        for(int j=1;j<=h-i;j++){
        System.out.print(" ");
        }

        System.out.println("");
    }

    //down pyramid
     for(int i=h-1; i>=1;i--){
        //space
        for(int j=1;j<=h-i;j++){
        System.out.print("   ");
        }

        //print
        for(int j=1;j<=2*i-1;j++){
        System.out.print(" * ");
 
        }
        
        //space
        for(int j=1;j<=h-i;j++){
        System.out.print(" ");
        }

        System.out.println("");
    }
}  
}  
    





