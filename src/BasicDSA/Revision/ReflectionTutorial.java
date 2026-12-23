package BasicDSA.Revision;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class ReflectionTutorial {
    public static void main(String[] args) throws Exception {
        Cat myCat = new Cat("Stella", 6);

        Field[] catFields = myCat.getClass().getDeclaredFields();
        for (Field field : catFields) {
            if (field.getName().equals("name")) {
                field.setAccessible(true);
                field.set(myCat, "Ankan");
            }
        }
        System.out.println(myCat.getName());

        Method[] methodFields = myCat.getClass().getDeclaredMethods();

        for (Method method : methodFields) {
            if (method.getName().equals("meow")) {
               method.invoke(myCat);
            }

            if (method.getName().equals("heyThisIsPrivate")) {
                method.setAccessible(true);
                method.invoke(myCat);
            }

            if (method.getName().equals("thisIsAPublicStaticMethod")) {
                method.invoke(null);
            }

            if (method.getName().equals("thisIsAPrivateStaticMethod")) {
                method.setAccessible(true);
                method.invoke(null);
            }
        }
    }
}