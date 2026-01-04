import templates.Template;
import templates.TemplateImpl1;
import templates.TemplateImpl2;

public class Test {
    public static void main(String[] args) {
        Template template = new TemplateImpl1();
        System.out.println(template.perform(3,5));

        template = new TemplateImpl2();
        System.out.println(template.perform(5,8));
    }
}
