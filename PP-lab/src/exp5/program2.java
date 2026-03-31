class MultiplicationTable {
    public synchronized void printTable(int number) {
        System.out.println("--- Table of " + number + " ---");
        for (int i = 1; i <= 5; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
            try {
                Thread.sleep(400); 
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
        System.out.println("Done with table of " + number + "\n");
    }
}

class ThreadOne extends Thread {
    MultiplicationTable table;
    ThreadOne(MultiplicationTable table) {
        this.table = table;
    }
    public void run() {
        table.printTable(5);
    }
}

class ThreadTwo extends Thread {
    MultiplicationTable table;
    ThreadTwo(MultiplicationTable table) {
        this.table = table;
    }
    public void run() {
        table.printTable(10);
    }
}

public class Main {
    public static void main(String[] args) {
        MultiplicationTable sharedTable = new MultiplicationTable();
        ThreadOne t1 = new ThreadOne(sharedTable);
        ThreadTwo t2 = new ThreadTwo(sharedTable);
        t1.start();
        t2.start();
    }
}