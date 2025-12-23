package app;

import app.annotations.Author;
import app.annotations.MethodInfo;

import java.lang.reflect.Method;

public class Main {

    public static void main(String[] args) {
        Class<?> clazz = ArrayUtils.class;
        scanForAuthors(clazz);
        System.out.println("\n=========================================\n");
        scanForMethodInfo(clazz);
    }

    private static void scanForAuthors(Class<?> clazz) {
        System.out.println(">>> SCANNING AUTHORS <<<");
        Method[] methods = clazz.getDeclaredMethods();

        for (Method method : methods) {
            if (method.isAnnotationPresent(Author.class)) {
                Author author = method.getAnnotation(Author.class);
                System.out.printf("Method: %-10s | Author: %s %s%n",
                        method.getName(),
                        author.firstName(),
                        author.lastName());
            }
        }
    }

    private static void scanForMethodInfo(Class<?> clazz) {
        System.out.println(">>> SCANNING METHOD INFO <<<");
        Method[] methods = clazz.getDeclaredMethods();

        for (Method method : methods) {
            if (method.isAnnotationPresent(MethodInfo.class)) {
                MethodInfo info = method.getAnnotation(MethodInfo.class);
                System.out.println("Method: " + info.name());
                System.out.println("Return Type: " + info.type());
                System.out.println("Description: " + info.description());
                System.out.println("---------------------------------");
            }
        }
    }
}
