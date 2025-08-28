import java.util.concurrent.RecursiveTask;

public class FactorialTask extends RecursiveTask<Long> {
    private final int start, end;
    private static final int THRESHOLD = 5;
    public FactorialTask(int n) {
        this(1, n);
    }

    private FactorialTask(int start, int end) {
        this.start = start;
        this.end = end;
    }

    @Override
    protected Long compute() {
        if (end - start <= THRESHOLD) {
            long res = 1L;
            for (int i = start; i <= end; i++) {
                res *= i;
            }
            return res;
        }
        int mid = (start + end) / 2;
        FactorialTask left = new FactorialTask(start, mid);
        FactorialTask right = new FactorialTask(mid + 1, end);

        left.fork();
        long rightRes = right.compute();
        long leftRes = left.join();

        return leftRes * rightRes;
    }
}
