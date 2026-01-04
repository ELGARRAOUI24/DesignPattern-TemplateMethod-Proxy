import controllers.Client;
import proxy.ProxyCache;
import proxy.SecuredProxy;
import services.IService;
import services.ServiceImpl;

public class Test {
    public static void main(String[] args) {
        IService cache = new ProxyCache();
        var securedProxy = new SecuredProxy();
        securedProxy.setPassword("2025");
        securedProxy.setTarget(cache);
        Client client = new Client();
        client.setService(securedProxy);
        System.out.println("Result = " + client.perform(23));
        System.out.println("Result = " + client.perform(23));
        System.out.println("Result = " + client.perform(23));
        System.out.println("Result = " + client.perform(23));


    }
}
