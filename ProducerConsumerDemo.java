import java.util.LinkedList;

class Buffer {
    private final LinkedList<Integer> list = new LinkedList<>();
    private final int LIMIT = 5;

    public synchronized void produce(int value) throws InterruptedException {
        while (list.size() == LIMIT) {
            System.out.println("Buffer full → Producer waiting...");
            wait();
        }

        list.add(value);
        System.out.println("Produced: " + value);

        notify(); 
    }

    public synchronized Integer consume() throws InterruptedException {
        while (list.isEmpty()) {
            System.out.println("Buffer empty → Consumer waiting...");
            wait();
        }

        Integer value = list.removeFirst();
        System.out.println("Consumed: " + value);

        notify(); 
        return value;
    }
}

class Producer extends Thread {
    Buffer buffer;

    Producer(Buffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        int value = 0;
        try {
            while (true) {
                buffer.produce(value++);
                Thread.sleep(1000);
            }
        } catch (Exception e) { }
    }
}

class Consumer extends Thread {
    Buffer buffer;

    Consumer(Buffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        try {
            while (true) {
                buffer.consume();
                Thread.sleep(1500);
            }
        } catch (Exception e) { }
    }
}

public class ProducerConsumerDemo {
    public static void main(String[] args) {
        Buffer buffer = new Buffer();

        new Producer(buffer).start();
        new Consumer(buffer).start();
    }
}
