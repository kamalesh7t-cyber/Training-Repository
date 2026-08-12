class Employee {
    String employeeName ="Kamalesh";
    int basicSalary=10000;
    void displayEmployee(){
        System.out.println(employeeName+" : "+basicSalary);
    }
}
class Manager extends Employee{
    int bonus=1000;
    int total=bonus+basicSalary;
    void display(){
        System.out.println(employeeName+" "+basicSalary+" "+bonus+" "+total);
    }
}
public class Vehicle1 {
    public static void main(String[] args) {
        Manager e = new Manager();
        e.displayEmployee();
        e.display();
    }
}
