public class DynamicScalingDemo {

    static class MathTask implements Runnable {
        private final int taskId;
        private double result = 0;

        public MathTask(int taskId) {
            this.taskId = taskId;
        }

        @Override
        public void run() {
            for (long i = 0; i < 10_000_000L; i++) {
                result += i * i * i + (i * taskId);
            }
        }

        public double getResult() {
            return result;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        int coreCount = Runtime.getRuntime().availableProcessors();
        System.out.println("Cores: " + coreCount);

        runTest(1);
        runTest(coreCount);
    }

    public static void runTest(int threadCount) throws InterruptedException {
        Thread[] threads = new Thread[threadCount];
        MathTask[] tasks = new MathTask[threadCount];

        long start = System.currentTimeMillis();

        for (int i = 0; i < threadCount; i++) {
            tasks[i] = new MathTask(i);
            threads[i] = new Thread(tasks[i]);
            threads[i].start();
        }

        for (int i = 0; i < threadCount; i++) {
            threads[i].join();
        }

        long end = System.currentTimeMillis();

        System.out.println("Threads: " + threadCount + " | Time: " + (end - start) + " ms");
    }
}