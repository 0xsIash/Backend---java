package task3;


import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Create 3 Languages
        Language l1 = new Language(1L, "English");
        Language l2 = new Language(2L, "French");
        Language l3 = new Language(3L, "German");

        // Create 3 Teachers
        Teacher t1 = new Teacher(1L, 15000L, "Ahmed");
        Teacher t2 = new Teacher(2L, 12000L, "Mona");
        Teacher t3 = new Teacher(3L, 18000L, "Ali");
        Teacher t4 = new Teacher(4L, 20000L, "Aya");

        // Set relationships
        t1.setLanguage(l1);
        t2.setLanguage(l1);
        t3.setLanguage(l2);
        t4.setLanguage(l3);

        l1.setTeacherList(Arrays.asList(t1, t2));
        l2.setTeacherList(List.of(t3));
        l3.setTeacherList(List.of(t4));

        // Print objects
        System.out.println(l1);
        System.out.println(l2);
        System.out.println(l3);
        System.out.println("==================================================");

        System.out.println(t1);
        System.out.println(t2);
        System.out.println(t3);
        System.out.println("==================================================");

        System.out.println(t1.getLanguage());
        System.out.println(t2.getLanguage());
        System.out.println(t3.getLanguage());
        System.out.println(t4.getLanguage());
        System.out.println("==================================================");

        System.out.println(l1.getTeacherList());
        System.out.println(l2.getTeacherList());
        System.out.println(l3.getTeacherList());
    }
}
