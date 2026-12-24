import java.util.Random;

public class Main {
    static final int SIZE = 100_000;
    static final int THREADS = 4;
    public static void main(String[] args) throws InterruptedException {
        int[] numbers = new int[SIZE];
        Random random = new Random();
        for (int i = 0; i < SIZE; i++) numbers[i] = random.nextInt(100);

        long start = System.nanoTime();
        long sum = 0;
        for (int number : numbers) sum += number;
        System.out.println("обычная сумма: " + sum);
        System.out.println("время: " + (System.nanoTime() - start) / 1000 + " мкс");

        Thread[] threads = new Thread[THREADS];
        long[] parts = new long[THREADS];
        start = System.nanoTime();
        for (int i = 0; i < THREADS; i++) {
            int index = i;
            // каждый поток считает только свой кусок массива
            int from = SIZE * i / THREADS;
            int to = SIZE * (i + 1) / THREADS;
            threads[i] = new Thread(() -> {
                for (int j = from; j < to; j++) parts[index] += numbers[j];
            });
            threads[i].start();
        }
        for (Thread thread : threads) thread.join();
        long total = 0;
        for (long part : parts) total += part;
        System.out.println("сумма потоками: " + total);
        System.out.println("время: " + (System.nanoTime() - start) / 1000 + " мкс");
        System.out.println("суммы совпали: " + (sum == total));
    }
}
