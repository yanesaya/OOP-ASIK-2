package models;

public abstract class Person implements Payable, Comparable<Person>{
    private static int counter = 0;
    private final int id;
    private String name;
    private String surname;
    public Person(String name, String surname){
        this();
        setName(name);
        setSurname(surname);
    }
    public Person(){
        counter++;
        id=counter;
    }
    @Override
    public int compareTo(Person other) {
        return Double.compare(this.getPaymentAmount(), other.getPaymentAmount());
    }
    public int getId() {return id;}
    public String getName(){return name;}
    public String getSurname(){return surname;}
    public abstract String getPosition();

    public void setName(String name) {
        this.name = name;
    }
    public void setSurname(String surname) {
        this.surname = surname;
    }
    @Override
    public String toString() {
        return id + "." + " " + name + " " + surname;
    }
}
