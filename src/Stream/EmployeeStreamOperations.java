package Stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeeStreamOperations {

    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee( 1,25,"Developer","Bhushan","27000"));
        employees.add(new Employee(2,25,"Mechanical","Aakash","25000"));
        employees.add(new Employee(3,25,"Agriculture","Ganesh","30000"));
        employees.add(new Employee(4,25,"HR","Shivani","29000"));

        employees.stream().sorted().forEach(System.out::println);

    }

}
