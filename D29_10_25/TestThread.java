package D29_10_25;

public class TestThread {
   public static void main(String args[]) {

      withoutSync WS = new withoutSync();

      ThreadDemo T1 = new ThreadDemo( "Thread - 1 ", WS );
      ThreadDemo T2 = new ThreadDemo( "Thread - 2 ", WS );

      T1.start();
      T2.start();
         try {
         T1.join();
         T2.join();
      } catch ( Exception e) {
         System.out.println("Interrupted");
      }
   }
}

