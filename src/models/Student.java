package models;

public class Student extends Person{
    private double gpa;
    public Student(String name, String surname, double gpa){
        super(name, surname);
        setGpa(gpa);
    }
    public Student(){
    }
    public int compareTo(Person other) {
        return super.compareTo(other);
    }
    @Override
    public double getPaymentAmount() {return gpa > 2.67 ? 36660 : 0;}
    @Override
    public String getPosition() {return "Student";}
    public double getGpa(){return gpa;}
    public void setGpa(double gpa){this.gpa = gpa;}
    @Override
    public String toString() {
        return "Student: " + super.toString();
    }
}
