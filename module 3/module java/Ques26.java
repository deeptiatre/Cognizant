class PrinterThread extends Thread {
    private String threadName;
    
    PrinterThread(String name) {
        this.threadName = name;
    }
    
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("[" + threadName + "] printing message " + i);
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                System.out.println(threadName + " was interrupted.");
            }
        }
    }
}

public class Ques26 {
    public static void main(String[] args) {
        PrinterThread t1 = new PrinterThread("Thread-1");
        PrinterThread t2 = new PrinterThread("Thread-2");
        
        t1.start();
        t2.start();
    }
}
