
class Patient {
    String patientName;
    int age;
    int daysAdmitted;
    double dailyCharge;

    public Patient(String patientName, int age, int daysAdmitted, double dailyCharge) {
        this.patientName = patientName;
        this.age = age;
        this.daysAdmitted = daysAdmitted;
        this.dailyCharge = dailyCharge;
    }

    public double calculateTotalBill() {
        double total = daysAdmitted * dailyCharge;
        if (daysAdmitted > 7) {
            total = total * 0.90; 
        }
        return total;
    }

    public void displayDetails() {
        System.out.println("Patient: " + patientName);
        System.out.println("Age: " + age);
        System.out.println("Days Admitted: " + daysAdmitted);
        System.out.println("Total Bill: $" + calculateTotalBill());
        System.out.println("--------------------");
    }
}


public class HospitalTest {
    public static void main(String[] args) {
        
        Patient p1 = new Patient("Shubh", 25, 5, 100.0);   
        Patient p2 = new Patient("Aayush", 34, 10, 100.0); 

        
        p1.displayDetails();
        p2.displayDetails();
    }
}