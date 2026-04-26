final public class EmployeeAudit {

    private final Integer id;
    private final String name;
    private final Integer salary;

    public EmployeeAudit(Integer id, String name, Integer salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Integer getSalary() {
        return salary;
    }

}


