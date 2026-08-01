class Employee {
    public void work() {
        System.out.println("Employee working...");
    }
    public double getSalary() {
        return 50000.0;
    }
}

class HRManager extends Employee {
    @Override
    public void work() {
        System.out.println("HR Manager is managing people.");
    }

    public void addEmployee() {
        System.out.println("Adding new employee...");
    }
}

public class p2 {
    public static void main(String[] args) {
        HRManager hr = new HRManager();
        hr.work();         // Specialized work
        hr.addEmployee();  // New method
        System.out.println("Salary: " + hr.getSalary()); 
    }
}