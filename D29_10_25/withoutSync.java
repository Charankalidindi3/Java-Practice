package D29_10_25;

public class withoutSync {
   public void printCount() {
      // try {
      //    for(int i = 5; i > 0; i--) {
      //       System.out.println("Counter   ---   "  + i );
      //    }
      // } catch (Exception e) {
      //    System.out.println("Thread  interrupted.");
      // }
   }
}

class ThreadDemo extends Thread {
   private Thread t;
   private String threadName;
   withoutSync WS;

   ThreadDemo( String name,  withoutSync ws) {
      threadName = name;
      WS=ws;
    }
   
   public void run() {
      WS.printCount();
      System.out.println("Thread " +  threadName + " exiting.");
   }

   public void start () {
      System.out.println("Starting " +  threadName );
      if (t == null) {
         t = new Thread (this, threadName);
         t.start ();
      }
   }
}

