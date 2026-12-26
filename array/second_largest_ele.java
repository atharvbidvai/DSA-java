package array;

public class second_largest_ele {
     int largest=-1;
        int secondlarge=-1;
        int smallest=-1;
        int secondsmallest=-1;

    void second_large_better(int[] arr){
        int n=arr.length;
        for (int i =0; i<n;i++){
            if(arr[i]>largest){
                largest=arr[i];
            }
        }
         for (int i =0; i<n;i++){
            if(arr[i]>secondlarge && arr[i]!=largest){
                secondlarge=arr[i];
            }}
        System.out.println("Largest Number is:"+largest);
        System.out.println("Second Largest Number is:"+secondlarge);
    }
    void second_large_optimal(int arr[]){
        int n=arr.length;
        for(int i=0;i<n;i++){
            if(arr[i]>largest){
                secondlarge=largest;
                largest=arr[i];
            }
            else if(arr[i]<largest && arr[i]>secondlarge){
                secondlarge=arr[i];
            }
        }
        System.out.println("Largest Number is:"+largest);
        System.out.println("Second Largest Number is:"+secondlarge);
    }
    void small_better(int arr[]){
        int n=arr.length;
        smallest=arr[0];
        secondsmallest=arr[0];
        for(int i=0;i<n;i++){
            if(arr[i]<smallest){
                smallest=arr[i];
            }
        }
        for(int i=0;i<n;i++){
            if(arr[i]<secondsmallest && arr[i]!=smallest ){
                secondsmallest=arr[i];
            }
        }
        System.out.println("small Number is:"+smallest);
        System.out.println("second small Number is:"+secondsmallest);
    }
    void small_optimal(int arr[]){
        int n=arr.length;
        smallest=arr[0];
        for(int i=0;i<n;i++){
            if(arr[i]<smallest){
                secondsmallest=smallest;
                smallest=arr[i];
            }
        }
        System.out.println("small Number is:"+smallest);
         System.out.println("second small Number is:"+secondsmallest);
    }
    void main() {
        int[] arr={3,4,5,6,8,8,9,9,6,8,2,10,11,1};
        second_largest_ele sle=new second_largest_ele();
       sle.second_large_better(arr);
       sle.second_large_optimal(arr);
       sle.small_better(arr);
       sle.small_optimal(arr);
    }
    
}
