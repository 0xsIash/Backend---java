package task2;

import java.util.List;

public class Doctor {
    private Long id;
    private Long salary;
    private String name;
    private List<Patient> patients;



    public Doctor(Long id, Long salary, String name) {
        this.id = id;
        this.salary = salary;
        this.name = name;
    }

    public List<Patient> getPatients() {
        return patients;
    }

    public void setPatients(List<Patient> patients) {
        this.patients = patients;
    }

    public Long getId() {
        return id;
    }

    public Long getSalary() {
        return salary;
    }

    public String getName() {
        return name;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setSalary(Long salary) {
        this.salary = salary;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "id=" + id +
                ", salary=" + salary +
                ", name='" + name + '\'' +
                '}';
    }
}
