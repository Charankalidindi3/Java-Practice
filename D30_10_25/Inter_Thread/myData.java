package D30_10_25.Inter_Thread;

public class myData {
    boolean ready = false;
    // public synchronized void sendSignal() {
    //     ready = true;
    //     System.out.println("Sending signal...");
    //     notify();
    // }

    public synchronized void waitForSignal() {
        try {
            System.out.println("Waiting...");
            while (!ready) {
                wait(); 
            }
            System.out.println("Got the signal!");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public synchronized void sendSignal() {
        ready = true;
        System.out.println("Sending signal...");
        notify();
    }

    
}
