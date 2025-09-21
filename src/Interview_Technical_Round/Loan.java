package Interview_Technical_Round;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

//Problem statement: filter out loans with incomplete status using stream api
public class Loan {

    private String id;
    private String status;

    public Loan(String id, String status) {
        this.id = id;
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Loan{id='" + id + "', status='" + status + "'}";
    }

    public static void main(String[] args) {
        List<Loan> loan = new ArrayList<>();
        loan.add(new Loan("1", "completed"));
        loan.add(new Loan("2", "incomplete"));
        loan.add(new Loan("3", "pending"));
        loan.add(new Loan("4", "incomplete"));
        loan.add(new Loan("5","completed"));

        //find list of loans which has incomplete status
        List<Loan> filteredLoans = loan.stream().filter(loans -> "incomplete".equals(loans.getStatus())).collect(Collectors.toList());

        filteredLoans.forEach(System.out::println);
        //filteredLoans.forEach(f-> System.out.println(f));
    }

}
