package sk.stu.fiit.parallelechoes.logic;

import java.lang.reflect.Constructor;
import java.util.logging.Logger;

public class ShadowFactory {
    private static final Logger logger = Logger.getLogger(ShadowFactory.class.getName());

    public static Shadow createShadow(String className, float x, float y, Mark target) {
        try {
            String fullName = className.contains(".") ? className
                : "sk.stu.fiit.parallelechoes.logic." + className;
            Class<?> clazz = Class.forName(fullName);
            Constructor<?> ctor = clazz.getConstructor(float.class, float.class, Mark.class);
            return (Shadow) ctor.newInstance(x, y, target);
        } catch (Exception e) {
            logger.severe("Cannot create shadow: " + className + " - " + e.getMessage());
            return null;
        }
    }
}
