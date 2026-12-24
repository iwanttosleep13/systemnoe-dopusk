import java.util.Random;

public class Main {
    static int[] numbers = new int[100000];

    static class SumThread extends Thread {
        int from, to;
        long sum;
        SumThread(int from, int to) {
            this.from = from;
            this.to = to;
        }
        public void run() {
            for (int i = from; i < to; i++) sum += numbers[i];
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Random random = new Random();
        for (int i = 0; i < numbers.length; i++) numbers[i] = random.nextInt(100);
        long start = System.nanoTime();
        long sum = 0;
        for (int x : numbers) sum += x;
        System.out.println("обычная сумма: " + sum);
        System.out.println("время: " + (System.nanoTime() - start) / 1000 + " мкс");

        start = System.nanoTime();
        SumThread[] threads = new SumThread[4];
        int part = numbers.length / 4;
        for (int i = 0; i < 4; i++) {
            threads[i] = new SumThread(i * part, (i + 1) * part);
            threads[i].start();
        }
        long total = 0;
        for (SumThread t : threads) {
            t.join();
            total += t.sum;
        }
        System.out.println("сумма потоками: " + total);
        System.out.println("время: " + (System.nanoTime() - start) / 1000 + " мкс");
        System.out.println("суммы совпали: " + (sum == total));
    }
}
