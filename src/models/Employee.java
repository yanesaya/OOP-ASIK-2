package models;

public class Employee extends Person{
    private String position;
    private double salary;
    public Employee(String name, String surname, String position, double salary){
        super(name, surname);
        setPosition(position);
        setSalary(salary);
    }
    public Employee(){
    }
    @Override
    public int compareTo(Person other) {
        return super.compareTo(other);
    }
    public double getPaymentAmount() {return salary;}
    @Override
    public String getPosition() {return position;}
    public double getSalary() {return salary;}
    public void setSalary(double salary) {
        this.salary = salary;
    }
    public void setPosition(String position) {
        this.position = position;
    }
    @Override
    public String toString() {
        return "Employee: " + super.toString();
    }
}
