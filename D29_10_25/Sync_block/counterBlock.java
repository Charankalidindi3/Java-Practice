package D29_10_25.Sync_block;

public class counterBlock {
    int count;
    // public void increment(){
    //     synchronized(this){
    //         count++;
    //     }
    // }

    private final Object lock = new Object();
    public void increment(){
        synchronized(lock){
            count++;

        }
    }
    
}
