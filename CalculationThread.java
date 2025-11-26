class CalculationThread extends Thread {
    private volatile boolean running = true;

 
    public void run() {
        System.out.println("CalculationThread started.");

        try {
            for (int i = 1; i <= 5 && running; i++) {
                System.out.println("Calculating square of " + i + ": " + (i * i));
                Thread.sleep(1000); 
            }
        } catch (InterruptedException e) {
            System.out.println("CalculationThread interrupted.");
        }

        System.out.println("CalculationThread stopped.");
    }
    public void stopThread() {
        running = false;
    }
}
class LoggingThread extends Thread {

    public void run() {
        System.out.println("LoggingThread started.");

        try {
            for (int i = 1; i <= 3; i++) {
                System.out.println("Logging data... entry " + i);
                Thread.sleep(1500);
            }
        } catch (InterruptedException e) {
            System.out.println("LoggingThread interrupted.");
        }

        System.out.println("LoggingThread finished.");
    }
}

