package D29_10_25.Syncronized;

public class counterCls {
    // private int Count =0;
    int count=0;
    public synchronized void increment(){
        count++;

    }
    // synchronized counterCls(){
    //     count++;
    // }
    // public int getCount(){
    //     return Count;
    // }
    
}
