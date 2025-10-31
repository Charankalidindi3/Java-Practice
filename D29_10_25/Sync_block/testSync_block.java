package D29_10_25.Sync_block;

public class testSync_block {
    public static void main(String[] args) {
        counterBlock cb = new counterBlock();

        Thread t1 = new Thread(()->{
            for(int i=0;i<1000;i++){
                cb.increment();
            }
        });
        Thread t2 = new Thread(()->{
            for(int i=0;i<1000;i++){
                cb.increment();
            }
        });
        t1.start();
        t2.start();

         try {
            t1.join();
            t2.join();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("count: "+ cb.count);
    }

    
}
