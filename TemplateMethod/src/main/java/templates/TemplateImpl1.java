package templates;

public class TemplateImpl1 extends Template {
    @Override
    public double compute(int a, int b) {
        return Math.sqrt(a*a + b*b);
    }

    @Override
    public int param1() {
        return 10;
    }
}
