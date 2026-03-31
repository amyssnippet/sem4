public class FinalizeDemo {
    
    String objectName;

    public FinalizeDemo(String name) {
        this.objectName = name;
    }

    public static void main(String[] args) {
        FinalizeDemo obj1 = new FinalizeDemo("Object 1");
        FinalizeDemo obj2 = new FinalizeDemo("Object 2");

        obj1 = null;
        obj2 = null;
        System.out.println("References have been set to null.");

        System.out.println("Calling System.gc()...");
        System.gc();
        
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("Main method ends.");
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println(this.objectName + " has been destroyed by the Garbage Collector.");
        super.finalize(); 
    }
}