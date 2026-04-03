import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


import java.util.ArrayList;
import java.util.List;

public final class Student {

    private final String name;
    private final List<String> subjects;

    public Student(String name, List<String> subjects) {
        this.name = name;
        this.subjects = new ArrayList<>(subjects); // defensive copy
    }

    public String getName() {
        return name;
    }

    public List<String> getSubjects() {
        return new ArrayList<>(subjects); // return copy
    }
}



public class Main {
    public static void main(String[] args) {


        List<EmployeeAudit> list =  new ArrayList<>();

        /*EmployeeAudit(id,name,salary)
using immutable Employee class in java and solve using streams
Employee Records
EmployeAudit (1,"a",1000),
(2,"b",1000),
(3,"c",2000),
(2,"b",2000),
(1,"a",3000),
(2,"b",3000),
(3,"c",3000),
(4,"d",5000),
(5,"e",5000)

output
first occurrence of salary having 5000 is "c" */

        list.stream(). EmployeAudit.getSalary()
    }
}

class EmployeeAudit {


}

