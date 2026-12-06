public class Employee {
    private String id;
    private String name;
    private int salary;


    public Employee() {

    }

    public Employee(String id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getAnnualSalary() {
        return salary * 12;
    }

    public int raisedSalary(int percent) {
        if (percent <= 0) {
            throw new IllegalArgumentException("percent must be positive and bigger than 0");
        }
        salary += (salary * percent) / 100;
        return salary;
    }

    public String getId() {
        return id;
    }

    private void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    private void setName(String name) {
        this.name = name;
    }

    public int getSalary() {
        return salary;
    }

    private void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "[ id = " + id +
                " name = " + name +
                " salary = " + salary +
                " ]";
    }
}
