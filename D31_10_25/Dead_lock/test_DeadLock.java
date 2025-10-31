package D31_10_25.Dead_lock;

public class test_DeadLock {

    public static void main(String[] args) {
        entry en = new entry();

        Thread entriedPerson1 = new Thread(()->en.person1());
        Thread entriedPerson2  = new Thread(()->en.person2());

        entriedPerson1.start();
        entriedPerson2.start();
        
    }
    
}
