package templates;

public abstract class Template {
    public double perform(int a, int b) {
        int n = param1();
        double result = 0;
        for (int i = 1; i <= n; i++) {
            double step = compute(a, b);
            result += step;
        }
        return result;
    }

    protected abstract double compute(int a, int b);

    protected abstract int param1();
}
