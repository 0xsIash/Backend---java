package task3;
import java.util.List;

public class Teacher {
    private Long id;
    private Long salary;
    private String name;


    private Language language;

    public Teacher(Long id, Long salary, String name) {
        this.id = id;
        this.salary = salary;
        this.name = name;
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

    public Language getLanguage() {
        return language;
    }

    public void setLanguage(Language language) {
        this.language = language;
    }

    @Override
    public String toString() {
        return "Teacher{" +
                "id=" + id +
                ", salary=" + salary +
                ", name='" + name + '\'' +
                '}';
    }

}
