package D31_10_25.Dead_lock;

public class entry {
    // boolean pass = true;
    final Object lockA = new Object();
    final Object lockB = new Object();
    public  void person1(){
        synchronized(lockA){
        try {
            // while (!pass) {
            // System.out.println("Waiting...");
            // wait();   
            Thread.sleep(1000);
        }
        // System.out.println("Got the signal!");
        catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
        
        synchronized(lockB){
            System.out.println("Person1 entered ....");

        }
        }

    }
    public void person2(){
        // try {
        //     while (!pass) {
        //     System.out.println("Waiting...");
        //     wait();   
        // }
        synchronized(lockB){
            System.out.println("Person2 loacked lockB");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
    
            }
        }
        synchronized(lockA){
            System.out.println("Person2 entered ... .");
        }
        // System.out.println("Got the signal!");
        // } catch (InterruptedException e) {
        //     System.out.println(e.getMessage());
        // }

    }

//     public synchronized void person3(){
//         pass =true;
//         System.out.println("Got the signalQ,Entering .......");
//         notify();
    
// }
}
