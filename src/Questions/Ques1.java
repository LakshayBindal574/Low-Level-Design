package Questions;

import java.util.ArrayList;

public class Ques1{
    public static void main(String[] args) {

        StudentManager sm = new StudentManager();

        // Register 40 students
        sm.createStudent(new Student(101, "Rahul", 20, "Java"));
        sm.createStudent(new Student(102, "Aman", 21, "Python"));
        sm.createStudent(new Student(103, "Priya", 19, "C++"));
        sm.createStudent(new Student(104, "Rohit", 22, "Java"));
        sm.createStudent(new Student(105, "Neha", 20, "Python"));
        sm.createStudent(new Student(106, "Vikas", 21, "C"));
        sm.createStudent(new Student(107, "Anjali", 19, "Java"));
        sm.createStudent(new Student(108, "Karan", 23, "Python"));
        sm.createStudent(new Student(109, "Pooja", 20, "C++"));
        sm.createStudent(new Student(110, "Arjun", 22, "Java"));

        sm.createStudent(new Student(111, "Sneha", 21, "Python"));
        sm.createStudent(new Student(112, "Deepak", 20, "C"));
        sm.createStudent(new Student(113, "Riya", 19, "Java"));
        sm.createStudent(new Student(114, "Mohit", 22, "Python"));
        sm.createStudent(new Student(115, "Kavita", 21, "C++"));
        sm.createStudent(new Student(116, "Nitin", 23, "Java"));
        sm.createStudent(new Student(117, "Simran", 20, "Python"));
        sm.createStudent(new Student(118, "Aakash", 19, "C"));
        sm.createStudent(new Student(119, "Meena", 22, "Java"));
        sm.createStudent(new Student(120, "Varun", 21, "Python"));

        sm.createStudent(new Student(121, "Sahil", 20, "C++"));
        sm.createStudent(new Student(122, "Isha", 19, "Java"));
        sm.createStudent(new Student(123, "Manish", 22, "Python"));
        sm.createStudent(new Student(124, "Divya", 21, "C"));
        sm.createStudent(new Student(125, "Rakesh", 23, "Java"));
        sm.createStudent(new Student(126, "Nisha", 20, "Python"));
        sm.createStudent(new Student(127, "Harsh", 19, "C++"));
        sm.createStudent(new Student(128, "Tanya", 22, "Java"));
        sm.createStudent(new Student(129, "Gaurav", 21, "Python"));
        sm.createStudent(new Student(130, "Komal", 20, "C"));

        sm.createStudent(new Student(131, "Yash", 19, "Java"));
        sm.createStudent(new Student(132, "Muskan", 22, "Python"));
        sm.createStudent(new Student(133, "Varsha", 21, "C++"));
        sm.createStudent(new Student(134, "Abhishek", 23, "Java"));
        sm.createStudent(new Student(135, "Payal", 20, "Python"));
        sm.createStudent(new Student(136, "Ajay", 19, "C"));
        sm.createStudent(new Student(137, "Sakshi", 22, "Java"));
        sm.createStudent(new Student(138, "Ravi", 21, "Python"));
        sm.createStudent(new Student(139, "Kirti", 20, "C++"));
        sm.createStudent(new Student(140, "Varun Sharma", 23, "Java"));

        // Print all students
        System.out.println("\n========== ALL STUDENTS ==========");
        sm.getAllStudents();

        // Update student
        System.out.println("\n========== UPDATE STUDENT ==========");
        sm.updateStudent(
                new Student(101, "Rahul Sharma", 22, "Spring Boot")
        );

        // Print after update
        System.out.println("\n========== UPDATED STUDENT LIST ==========");
        sm.getAllStudents();
    }
}
class StudentManager{
    private ArrayList<Student> studentList = new ArrayList<>();

    public void createStudent(Student s){
        boolean exist = studentList.stream()
                .anyMatch(student -> student.getSid() == s.getSid());
        if(exist){
            System.out.println("Student with this id already exist");
            return;
        }
        studentList.add(s);
        System.out.println("Student Registered successfully");
    }
    public void updateStudent(Student s){

        for(Student student : studentList){

            if(student.getSid() == s.getSid()){

                student.setName(s.getName());
                student.setAge(s.getAge());
                student.setCourse(s.getCourse());

                System.out.println("Student updated successfully");
                return;
            }
        }

        System.out.println("Student with this id does not exist");
    }
    public void deleteStudent(int id){
        Student existingStudent = studentList.stream()
                .filter(student -> student.getSid() == id)
                .findFirst()
                .orElse(null);
        if(existingStudent == null) {
            System.out.println("No student Exist");
            return;
        }
        studentList.remove(existingStudent);
        System.out.println("Student Deleted Successfully");
    }
    public void getStudent(int id){
        Student student = studentList.stream()
                .filter(s -> s.getSid() == id)
                .findFirst()
                .orElse(null);
        if(student == null) {
            System.out.println("No student Exist");
            return;
        }
        System.out.println("Student ID: " + student.getSid());
        System.out.println("Name: " + student.getName());
        System.out.println("Age: " + student.getAge());
        System.out.println("Course: " + student.getCourse());

        System.out.println("--------------------------");
    }
    public void getAllStudents(){
        if (studentList.isEmpty()) {
            System.out.println("No students registered yet.");
            return;
        }
        for(Student student : studentList){
            System.out.println("Student ID: " + student.getSid());
            System.out.println("Name: " + student.getName());
            System.out.println("Age: " + student.getAge());
            System.out.println("Course: " + student.getCourse());
            System.out.println("--------------------------");
        }
    }
}
class Student{
    private int sid;
    private String name;
    private int age;
    private String course;

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }
    public Student(int sid, String name, int age, String course){
        this.sid = sid;
        this.name = name;
        this.age = age;
        this.course = course;
    }
}