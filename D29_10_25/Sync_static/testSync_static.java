package D29_10_25.Sync_static;

public class testSync_static {
    public static void main(String[] args) {
        staticCounter sc = new staticCounter();

        Thread t1 = new Thread(()->{
            for(int i=0;i<100;i++){
                sc.increment();
            }
        });
        Thread t2 = new Thread(()->{
            for(int i=0;i<100;i++){
                sc.increment();
            }
        });
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
            System.out.println("count: "+ sc.getCount());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        // System.out.println("count: "+ sc.getCount());

    }
    
}
