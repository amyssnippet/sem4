public class GCDemo {
    public static void main(String[] args) {
        Runtime runtime = Runtime.getRuntime();
        
        System.out.println("Memory Status");
        System.out.println("Total Memory: " + runtime.totalMemory());
        System.out.println("Free Memory initially: " + runtime.freeMemory());
        for (int i = 0; i < 500000; i++) {
            String garbage = new String("Disposable Object " + i);
        }

        System.out.println("\nFree Memory after creating unreferenced objects: " + runtime.freeMemory());

        System.gc(); 
        
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\nFree Memory after calling System.gc(): " + runtime.freeMemory());
    }
}