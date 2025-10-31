package D29_10_25.Syncronized;

import org.w3c.dom.css.Counter;

public class TestSync {
    public static void main(String[] args) {
        counterCls co = new counterCls();
        Thread t1 = new Thread(()->{
            for(int i=0;i<1000;i++){
                co.increment();
            }
        });
        Thread t2 = new Thread(()->{
            for(int j=0;j<1000;j++){
                co.increment();
            }
        });

        t1.start();
        t2.start();

        // t1.join();
        // t2.join();
        // try {
        //     t1.join();
        //     t2.join();
        // } catch (Exception e) {
        //     System.out.println(e.getMessage());
        // }
         try {
            t1.join();
            t2.join();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        // System.err.println("Count value: "+ co.getCount());
        System.out.println("Count: "+ co.count  );
    }

    
}
