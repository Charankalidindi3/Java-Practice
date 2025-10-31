package D30_10_25.Inter_Thread;

public class Simplecom {
    public static void main(String[] args) {
        myData data = new myData();

        Thread waiter = new Thread(() -> data.waitForSignal());
        Thread sender = new Thread(() -> data.sendSignal());

        waiter.start();
        sender.start();
    }

    
}
