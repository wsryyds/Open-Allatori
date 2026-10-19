package com.allatori.util;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class MainClassInvoker {
    public ClassLoader classLoader;

    public MainClassInvoker(ClassLoader classLoader) {
        this.classLoader = classLoader;
    }

    public MainClassInvoker() {
        this(getDefaultClassLoader());
    }

    public void invokeMain(String text, String[] args) throws ClassNotFoundException {
        try {
            Method method = this.classLoader.loadClass(text).getMethod("main", args.getClass());
            int modifiers = method.getModifiers();
            Class<?> returnType = method.getReturnType();
            if (!Modifier.isPublic(modifiers) || !Modifier.isStatic(modifiers) || Modifier.isAbstract(modifiers) || returnType != Void.TYPE) {
                throw new NoSuchMethodException();
            }
            try {
                method.invoke(null, args);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        } catch (NoSuchMethodException noSuchMethodException) {
            System.out.println("In class " + text + ": public static void main(String[] argv) is not defined");
        }
    }

    public static ClassLoader getDefaultClassLoader() {
        String property = System.getProperty("bcel.classloader");
        String text = property;
        if (property == null || "".equals(text)) {
            text = "com.allatori.IiIIIiiIIi";
        }
        try {
            return (ClassLoader) Class.forName(text).newInstance();
        } catch (Exception exception) {
            throw new RuntimeException(exception.toString());
        }
    }

    public static void main(String[] args) throws ClassNotFoundException {
        if (args.length == 0) {
            System.out.println("Missing class name.");
            return;
        }
        String text = args[0];
        String[] secondaryTextArray = new String[args.length - 1];
        System.arraycopy(args, 1, secondaryTextArray, 0, secondaryTextArray.length);
        new MainClassInvoker().invokeMain(text, secondaryTextArray);
    }
}
