package isp.lab6.exercise1;
import java.util.ArrayList;
import java.util.List;

public class StudentManagement {  // Fixed class name typo
    private List<Student> students;

    public StudentManagement() {  // Fixed constructor name
        this.students = new ArrayList<>();
    }

    public boolean addStudent(Student student) {
        for(Student s : students){
            if(s.getId().equals(student.getId())){  // Fixed comparison (use equals instead of ==)
                return false;
            }
        }
        students.add(student);
        return true;
    }

    public boolean addGradeToStudent(String studentId, String subject, int grade) {  // Fixed method signature
        Student student = findStudentById(studentId);
        if(student != null){  // Fixed logic (was checking for null incorrectly)
            student.addGrade(subject, grade);  // Added missing method call
            return true;
        }
        return false;
    }

    public boolean removeStudent(String studentId) {  // Fixed parameter type
        Student student = findStudentById(studentId);
        if(student != null){  // Fixed logic (was checking for null incorrectly)
            students.remove(student);  // Fixed removal (remove the student object, not the ID)
            return true;
        }
        return false;
    }

    public boolean updateStudentInfo(String studentId, String newName){
        Student student = findStudentById(studentId);
        if(student != null){
            student.setName(newName);
            return true;
        }
        return false;
    }

    public double calculateAverageGrade(String studentId) {
        Student student = findStudentById(studentId);
        if(student != null){
            return student.calculateAverageGrade();
        }
        return -1;
    }

    public void displayStudents() {
        if(students.isEmpty()){
            System.out.println("No students found");
            return;
        }
        System.out.println("List of students:");
        for(Student s : students){
            System.out.println(s);
        }
    }

    public Student findStudentById(String studentId) {
        for(Student s : students){
            if(s.getId().equals(studentId)){
                return s;
            }
        }
        return null;
    }

    public List<Student> getStudents() {
        return students;
    }
}