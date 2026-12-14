package task2;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        // Create 3 Patients
        Patient p1 = new Patient(1L, 25, "Ahmed");
        Patient p2 = new Patient(2L, 30, "Mona");
        Patient p3 = new Patient(3L, 40, "Ali");

        // Create 3 Doctors
        Doctor d1 = new Doctor(1L, 15000L, "Mohamed");
        Doctor d2 = new Doctor(2L, 20000L, "Sara");
        Doctor d3 = new Doctor(3L, 18000L, "Omar");

        // Set relationships
        p1.setDoctors(Arrays.asList(d1, d2));
        p2.setDoctors(Arrays.asList(d2, d3));
        p3.setDoctors(Arrays.asList(d1, d3));

        d1.setPatients(Arrays.asList(p1, p3));
        d2.setPatients(Arrays.asList(p1, p2));
        d3.setPatients(Arrays.asList(p2, p3));

        // Print
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        System.out.println("======================================");

        System.out.println(d1);
        System.out.println(d2);
        System.out.println(d3);
        System.out.println("======================================");

        System.out.println(p1.getDoctors());
        System.out.println(p2.getDoctors());
        System.out.println(p3.getDoctors());
        System.out.println("======================================");

        System.out.println(d1.getPatients());
        System.out.println(d2.getPatients());
        System.out.println(d3.getPatients());
    }
}
