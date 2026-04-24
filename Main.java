class SharedResource {
    private int value;
    private boolean bChanged = false;

    public synchronized void set(int value) {
        this.value = value;
        bChanged = true;
        notify();
    }

    public synchronized int get() {
        while (!bChanged) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Thread interrupted");
            }
        }

        bChanged = false;
        return value;
    }
}

class Producer extends Thread {
    private SharedResource resource;

    public Producer(SharedResource resource) {
        this.resource = resource;
    }

    public void run() {
        resource.set(100);
        System.out.println("Producer produced: 100");
    }
}

class Consumer extends Thread {
    private SharedResource resource;

    public Consumer(SharedResource resource) {
        this.resource = resource;
    }

    public void run() {
        int value = resource.get();
        System.out.println("Consumer consumed: " + value);
    }
}

public class Main {
    public static void main(String[] args) {
        SharedResource resource = new SharedResource();

        Consumer consumer = new Consumer(resource);
        Producer producer = new Producer(resource);

        consumer.start();
        producer.start();
    }
