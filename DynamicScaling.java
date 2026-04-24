import java.util.Arrays;

public class DynamicScaling {
    public static void main(String[] args) throws InterruptedException {
        int cores = Runtime.getRuntime().availableProcessors();
        System.out.println("Logical processors: " + cores);

        long startSingle = System.nanoTime();
        MathTask singleTask = new MathTask(0);
        singleTask.run();
        long endSingle = System.nanoTime();
        System.out.println("1 thread time: " + (endSingle - startSingle) / 1_000_000 + " ms");

        Thread[] threads = new Thread[cores];
        long startMulti = System.nanoTime();
        for (int i = 0; i < cores; i++) {
            threads[i] = new Thread(new MathTask(i));
            threads[i].start();
        }
        for (Thread t : threads) {
            t.join();
        }
        long endMulti = System.nanoTime();
        System.out.println(cores + " threads time: " + (endMulti - startMulti) / 1_000_000 + " ms");
    }
}

class MathTask implements Runnable {
    private final int j;

    public MathTask(int j) {
        this.j = j;
    }

    @Override
    public void run() {
        long sum = 0;
        for (int i = 1; i <= 10_000_000; i++) {
            sum += i * i * i + i * j;
        }
        if (sum == -1) System.out.print("");
    }
}