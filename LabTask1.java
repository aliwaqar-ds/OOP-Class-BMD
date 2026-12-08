import java.util.Date;
class Person{
    protected String name;
    protected String address;
    protected int phoneNo;
    protected String emailadress;


    Person(){
        name = "ali";
        address = "Islamabad";
        phoneNo = 0312;
        emailadress = "ali@gmail.com";
    }

    Person(String a, String b, int c, String d){
        name = a;
        address = b;
        phoneNo = c;
        emailadress = d;
    }

    void display(){
        System.out.println("Name " + name + " Address " + address
                + " phone no " + phoneNo + " email address " + emailadress);
    }
}

class Student extends Person{
    private String status;

    Student(){
        super();
        status = "Student";
    }

    Student(String a, String b, int c, String d, String e){
        super(a,b,c,d);
        status = e;
    }
    void display(){
        super.display();
        System.out.println(" Status : " + status);
    }
}

class Employee extends Person{
    private String office;
    private int Salary;
    private Date dateHired;

    Employee(){
        super();
        office = "School";
        Salary = 10;
        dateHired = new Date();
    }

    Employee(String a, String b, int c, String d, String e, int f){
        super(a,b,c,d);
        office = e;
        Salary = f;
        dateHired = new Date();
    }

    void display(){
        super.display();
        System.out.println("Office " + office + " Salary " + Salary + " Date Hired: " + dateHired);
    }
}

class Faculty extends Employee {
    private int office_hours;
    private int rank;

    Faculty() {
        super();
        office_hours = 9;
        rank = 17;
    }

    Faculty(String a, String b, int c, String d, String e, int f, int g, int h) {
        super(a, b, c, d, e, f);
        office_hours = g;
        rank = h;
    }

    void display(){
        super.display();
        System.out.println("Office hours " + office_hours + " Rank " + rank);
    }
}

class Staff extends Employee{
    private String title;

    Staff(){
        super();
        title = "teacher";
    }

    Staff(String a, String b, int c, String d, String e, int f, String g){
        super(a, b, c, d, e, f);
        title = g;
    }
    void display(){
        super.display();
        System.out.println("Title : " + title);
    }
}

class runner{
    public static void main(String[] args){
        Student s1 = new Student();
        Faculty f1 = new Faculty();
        Staff st1 = new Staff();
        s1.display();
        System.out.println("==============");
        f1.display();
        System.out.println("==============");
        st1.display();
    }
}
