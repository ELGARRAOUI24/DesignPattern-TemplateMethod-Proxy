package templates;

public class TemplateImpl2 extends Template {
    @Override
    public double compute(int a, int b) {
        return a*b;
    }

    @Override
    public int param1() {
        return 4;
    }
}
