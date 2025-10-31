package D29_10_25.Sync_static;

public class staticCounter {
    // int count=0;
    private static int count=0;

    public static void increment(){
        // synchronized(){
        //     count++;
        // }
        synchronized(staticCounter.class){
            count++;

        }
    }
    public int getCount(){
        return count;
    }
    
}
