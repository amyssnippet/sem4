class SharedResource {
    public synchronized void printMessage(String threadName) {
        System.out.println(">>> " + threadName + " has entered the synchronized method.");
        for (int i = 1; i <= 3; i++) {
            System.out.println(threadName + " is working on step " + i);
            try {
                Thread.sleep(500); 
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
        System.out.println("<<< " + threadName + " has finished and released the lock.\n");
    }
}

class MyThread extends Thread {
    SharedResource resource;
    String threadName;

    MyThread(SharedResource resource, String name) {
        this.resource = resource;
        this.threadName = name;
    }

    public void run() {
        resource.printMessage(threadName);
    }
}

public class Main {
    public static void main(String[] args) {
        SharedResource sharedObj = new SharedResource();

        MyThread t1 = new MyThread(sharedObj, "Thread-A");
        MyThread t2 = new MyThread(sharedObj, "Thread-B");

        t1.start();
        t2.start();
    }
}