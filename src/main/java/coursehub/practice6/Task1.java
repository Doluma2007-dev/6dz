package coursehub.practice6;

import coursehub.practice6.strings.StringIdentityDemo;

/** Задание 1: String identity и value. */
public class Task1 {
    public static void main(String[] args) {
        System.out.println("литерал == литерал       : " + StringIdentityDemo.literalsIdentical());
        System.out.println("литерал == new String    : " + StringIdentityDemo.newStringIdentical());
        System.out.println("литерал == runtime concat: " + StringIdentityDemo.runtimeConcatIdentical());
        System.out.println("литерал == compile concat: " + StringIdentityDemo.compileTimeConcatIdentical());
        System.out.println("литерал == intern()      : " + StringIdentityDemo.internIdentical());
        System.out.println("equals для new String    : " + StringIdentityDemo.sameText("java", new String("java")));
        System.out.println("Правило: сравнивать текст через equals/Objects.equals, а не ==; intern() для корректности не нужен.");
    }
}
