package main.java.threads;


import java.util.concurrent.BlockingDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

class PrintJob {
    private final String documentName;
    private final int pages;

    PrintJob(String documentName, int pages) {
        this.documentName = documentName;
        this.pages = pages;
    }

    public String getDocumentName() {
        return documentName;
    }

    public int getPages() {
        return pages;
    }

}

class Printer implements Runnable {
    private final BlockingQueue<PrintJob> jobQueue;

    Printer(BlockingQueue<PrintJob> jobQueue) {
        this.jobQueue = jobQueue;
    }

    @Override
    public void run() {

        try {
            while (true) {
                PrintJob job = jobQueue.take();
                System.out.println("[Printer ] Printing :" + job.getDocumentName() + "(" + job.getPages() + ")");
                Thread.sleep(job.getPages() * 500L);
                System.out.println("[Printer] Finished:" + job.getDocumentName());
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}

class User implements Runnable {
    private final String userName;
    private final BlockingQueue<PrintJob> jobQueue;

    User(String userName, BlockingQueue<PrintJob> jobQueue) {
        this.userName = userName;
        this.jobQueue = jobQueue;
    }

    @Override
    public void run() {

        try {
            for (int i=0; i< 5; i++) {
                PrintJob job = new PrintJob(userName + "_Doc"+ i, (int) (Math.random() * 5 + 1));
                jobQueue.put(job);
                System.out.println(" [USER: " + userName + "] Submitted: "+ job.getDocumentName());
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}
public class PrinterProblem {
public static void main(String args[]) {
    BlockingQueue<PrintJob> jobQueue = new LinkedBlockingQueue<>(10);
    Thread printerThread = new Thread(new Printer(jobQueue));
    printerThread.start();
    Thread user1 = new Thread(new User("Durga", jobQueue));
    Thread user2 = new Thread(new User("Bod", jobQueue));
    Thread user3 = new Thread(new User("Charle", jobQueue));

    user1.start();
    user2.start();
    user3.start();
}

}


