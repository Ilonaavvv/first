import java.util.*;
import java.lang.*;
import java.io.*;


public class Main {
    public static void main(String[] args) {
        User users[] = new User[15];
                                       // 5 Users
        users[0] = new User(1, "user1", "pass1", "Ivan", "Petrov");
        users[1] = new User(2, "user2", "pass2", "Anna", "Sidorova");
        users[2] = new User(3, "user3", "pass3", "Oleg", "Ivanov");
        users[3] = new User(4, "user4", "pass4", "Masha", "Smirnova");
        users[4] = new User(5, "user5", "pass5", "Pavel", "Kozlov");
                                        // 5 Staff
        Staff st1 = new Staff(6, "staff1", "pass6", "Sergey", "Popov", 150000);
        st1.addSubject("Math");
        st1.addSubject("Physics");

        Staff st2 = new Staff(7, "staff2", "pass7", "Irina", "Morozova", 180000);
        st2.addSubject("Chemistry");

        Staff st3 = new Staff(8, "staff3", "pass8", "Dmitry", "Volkov", 200000);
        st3.addSubject("History");
        st3.addSubject("Geography");

        Staff st4 = new Staff(9, "staff4", "pass9", "Natalia", "Fedorova", 160000);
        st4.addSubject("Biology");

        Staff st5 = new Staff(10, "staff5", "pass10", "Andrey", "Kuznetsov", 170000);
        st5.addSubject("English");

        users[5] = st1;
        users[6] = st2;
        users[7] = st3;
        users[8] = st4;
        users[9] = st5;
                                               // 5 Students
        Student s1 = new Student(11, "stud1", "pass11", "Alex", "Semenov", 3.8);
        s1.addCourse("Java");
        s1.addCourse("Python");

        Student s2 = new Student(12, "stud2", "pass12", "Elena", "Markova", 3.5);
        s2.addCourse("C++");

        Student s3 = new Student(13, "stud3", "pass13", "Mikhail", "Orlov", 3.9);
        s3.addCourse("Dart");
        s3.addCourse("Kotlin");

        Student s4 = new Student(14, "stud4", "pass14", "Svetlana", "Belova", 3.2);
        s4.addCourse("HTML");
        s4.addCourse("CSS");

        Student s5 = new Student(15, "stud5", "pass15", "Roman", "Nikolaev", 4.0);
        s5.addCourse("JavaScript");

        users[10] = s1;
        users[11] = s2;
        users[12] = s3;
        users[13] = s4;
        users[14] = s5;

        for (User u : users) {
            System.out.println("================================");
            u.getData();
        }
    }
}


class User {
    protected int id;
    protected String login;
    protected String password;
    protected String name;
    protected String surname;

    public User() {}

    public User(int id, String login, String password, String name, String surname) {
        this.id = id;
        this.login = login;
        this.password = password;
        this.name = name;
        this.surname = surname;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public void getData() {
        System.out.println("ID: " + id);
        System.out.println("Login: " + login);
        System.out.println("Password: " + password);
        System.out.println("Name: " + name);
        System.out.println("Surname: " + surname);
    }
}


class Staff extends User {
    private double salary;
    private String subjects[] = new String[100];
    private int indexOfSubject = 0;

    public Staff() {
        super();
    }

    public Staff(int id, String login, String password, String name, String surname, double salary) {
        super(id, login, password, name, surname);
        this.salary = salary;
    }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public void addSubject(String subject) {
        if (indexOfSubject < subjects.length) {
            subjects[indexOfSubject] = subject;
            indexOfSubject++;
        }
    }

    public void printSubjects() {
        System.out.println("Subjects:");
        for (int i = 0; i < indexOfSubject; i++) {
            System.out.println("- " + subjects[i]);
        }
    }

    @Override
    public void getData() {
        super.getData();
        System.out.println("Salary: " + salary);
        printSubjects();
    }
}


class Student extends User {
    private double gpa;
    private String courses[] = new String[100];
    private int indexOfCourses = 0;

    public Student() {
        super();
    }

    public Student(int id, String login, String password, String name, String surname, double gpa) {
        super(id, login, password, name, surname);
        this.gpa = gpa;
    }

    public double getGpa() { return gpa; }
    public void setGpa(double gpa) { this.gpa = gpa; }

    public void addCourse(String course) {
        if (indexOfCourses < courses.length) {
            courses[indexOfCourses] = course;
            indexOfCourses++;
        }
    }

    public void printCourses() {
        System.out.println("Courses:");
        for (int i = 0; i < indexOfCourses; i++) {
            System.out.println("- " + courses[i]);
        }
    }

    @Override
    public void getData() {
        super.getData();
        System.out.println("GPA: " + gpa);
        printCourses();
    }
}