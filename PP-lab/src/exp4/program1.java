class T1 extends Thread {
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(Thread.currentThread().getName() + " is running");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        T1 a = new T1();
        T1 b = new T1();
        a.start();
        b.start();
    }
}