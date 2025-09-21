package Stream;

public class Employee {
    
    public int id;
    public String name;
    public String department;
    public String salary;
    public double age;

    public Employee(){}
    
    public Employee(int id, double age, String department, String name, String salary) {
        this.id = id;
        this.age = age;
        this.department = department;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getAge() {
        return age;
    }

    public void setAge(double age) {
        this.age = age;
    }

    public String getSalary() {
        return salary;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
