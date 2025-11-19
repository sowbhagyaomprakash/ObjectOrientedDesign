import com.sow.java.Cat;
import com.sow.java.RunImmediately;
import com.sow.java.VeryImportant;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class Main {
//
//    static {
//        System.out.println("sowbhagya");
//    }
    public static void main(String[] args) throws InvocationTargetException, IllegalAccessException {
        Cat myCat = new Cat("Sow");

        if (myCat.getClass().isAnnotationPresent(VeryImportant.class)) {
            System.out.println("its important");
        }

        for (Method method : myCat.getClass().getMethods()) {
            if (method.isAnnotationPresent(RunImmediately.class)) {
                RunImmediately annotation = method.getAnnotation(RunImmediately.class);
                for (int i = 0;i < annotation.time();i++) {
                    method.invoke(myCat);
                }
            }
        }
    }
}
