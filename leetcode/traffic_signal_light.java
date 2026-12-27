package leetcode;

public class traffic_signal_light {
    
    public String trafficSignal(int timer) {
        if (timer==0){
             return "green";
        }
        else if(timer==30){
           return "orange";

        }else if(timer>30 && timer<=90){
            return "red";
        }
        else{
             return "invalid";
        }
     
    }
    void main() {
        traffic_signal_light tsl=new traffic_signal_light();
        System.out.println(tsl.trafficSignal(5));
    }
}
    

