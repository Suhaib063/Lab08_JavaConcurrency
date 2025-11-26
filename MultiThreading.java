public class MultiThreading {

    public static void main(String[] args) throws InterruptedException {

        CalculationThread t1 = new CalculationThread();
        LoggingThread t2 = new LoggingThread();

        t1.start();   
        t1.join();   

        t2.start();  

        t1.stopThread();
    }
}
