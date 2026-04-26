import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmployeeExample {


    public static void main (String args[]){

       List<EmployeeAudit> list = new ArrayList<>();

       list.add(new EmployeeAudit(1,"a",1000));
        list.add(new EmployeeAudit(2,"b",1000));
        list.add(new EmployeeAudit(3,"c",2000));
        list.add(new EmployeeAudit(2,"b",2000));
        list.add(new EmployeeAudit(1,"a",3000));
        list.add(new EmployeeAudit(2,"b",3000));
        list.add(new EmployeeAudit(3,"c",3000));
        list.add(new EmployeeAudit(4,"d",5000));
        list.add(new EmployeeAudit(5,"e",5000));

     Map<Integer, List<EmployeeAudit>> map =

     list.stream().collect(Collectors.groupingBy(EmployeeAudit::getId));



     System.out.println(map);

    }
}


/*
import java.util.*;
import java.util.stream.*;

public class EmployeeAudit {

    public static void main(String[] args) {

        List<Employee> employees = List.of(
                new Employee(1, "a", 1000),
                new Employee(2, "b", 1000),
                new Employee(3, "c", 2000),
                new Employee(2, "b", 2000),
                new Employee(1, "a", 3000),
                new Employee(2, "b", 3000),
                new Employee(3, "c", 3000),
                new Employee(4, "d", 5000),
                new Employee(5, "e", 5000)
        );

        Map<Integer, Integer> runningTotal = new HashMap<>();

        Optional<String> result = employees.stream()
                .filter(emp -> {
                    int total = runningTotal.getOrDefault(emp.getId(), 0) + emp.getSalary();
                    runningTotal.put(emp.getId(), total);
                    return total == 5000;
                })
                .map(Employee::getName)
                .findFirst();

        System.out.println(result.orElse("Not Found"));
    }
}


final class Employee {
    private final int id;
    private final String name;
    private final int salary;

    public Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getSalary() {
        return salary;
    }
}
*/