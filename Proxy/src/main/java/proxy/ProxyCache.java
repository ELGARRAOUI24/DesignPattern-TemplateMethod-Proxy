package proxy;

import services.IService;
import services.ServiceImpl;

import java.util.HashMap;
import java.util.Map;

public class ProxyCache implements IService {
    private ServiceImpl serviceImpl;
    private Map<Integer, Double> cacheMap = new HashMap<>();
    @Override
    public double compute(int t) {
        if(serviceImpl == null)
            serviceImpl = new ServiceImpl();
        if(!cacheMap.containsKey(t)){
            double result = serviceImpl.compute(t);
            cacheMap.put(t, result);
        }
        return cacheMap.get(t);
    }
}
