package mysys.factory;

import org.apache.commons.io.IOUtils;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//创建对象 工厂模式
public class BeanFactory {
    private static Map<String, Object> map = new HashMap<>();
    static {
        //
        InputStream resourceAsStream=BeanFactory.class.getClassLoader().getResourceAsStream("beans.properties");
        //读取配置文件，创建对象并放入map中

        try{
            List<String> strings=IOUtils.readLines(resourceAsStream);
            for(int i=0;i<strings.size();i++){
                String s=strings.get(i);
                String[] split=s.split("=");
                //System.out.println(split[0]);
                //System.out.println(split[1]);
                String key=split[0];
                String cls=split[1];
                Class<?> aClass=Class.forName(cls);
                Object o=aClass.newInstance();
                map.put(key,o);
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    public static Object getBean(String key){
        //System.out.println("");
        return map.get(key);
    }
}
