
class Person {
    int id;
    String name;
    double basicSalary;
    static String collegeName = "Islington College"; 

    
    public Person(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    public double calculateAnnualSalary() {
        return basicSalary * 12;
    }
}

class Teacher extends Person {
    String subject;
    double bonus;

    public Teacher(int id, String name, double basicSalary, String subject, double bonus) {
        super(id, name, basicSalary); 
        this.subject = subject;
        this.bonus = bonus;
    }

    @Override
    public double calculateAnnualSalary() {
        
        return super.calculateAnnualSalary() + bonus;
    }
}


class Staff extends Person {
    int workingHours;
    double ratePerHour;

    public Staff(int id, String name, double basicSalary, int workingHours, double ratePerHour) {
        super(id, name, basicSalary);
        this.workingHours = workingHours;
        this.ratePerHour = ratePerHour;
    }

    
    public double calculateSalary() {
        return workingHours * ratePerHour;
    }
}


public class SchoolApp {
    public static void main(String[] args) {
        
        Teacher t1 = new Teacher(101, "Mr. Bhatt", 3000.0, "Java Programming", 5000.0);
        
        
        Staff s1 = new Staff(202, "Ms. Joshi", 0.0, 160, 15.0);

        
        System.out.println("--- Teacher Details ---");
        System.out.println("Name: " + t1.name);
        System.out.println("Annual Salary (with bonus): $" + t1.calculateAnnualSalary());

        System.out.println("\n--- Staff Details ---");
        System.out.println("Name: " + s1.name);
        System.out.println("Monthly Salary: $" + s1.calculateSalary());

        
        System.out.println("\nCollege Name: " + Person.collegeName);
    }
}