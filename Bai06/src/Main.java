/* 
class StudentManager {
    private String studentId;
    private String name;
    private double gpa;

    private String courseId;
    private String courseName;
    private int credits;

    private double midtermScore;
    private double finalScore;
    private double assignmentScore;

    public double calculateFinalGrade() {
        return assignmentScore * 0.2 + midtermScore * 0.3 + finalScore * 0.5;
    }

    public String getAcademicStatus() {
        double grade = calculateFinalGrade();
        if (grade >= 8.5) return "Giỏi";
        if (grade >= 7.0) return "Khá";
        if (grade >= 5.5) return "Trung bình";
        return "Yếu";
    }

    public void printTranscript() {
        System.out.println("Sinh viên: " + name + " (" + studentId + ")");
        System.out.println("Môn học: " + courseName + " (" + courseId + ") - " + credits + " tín chỉ");
        System.out.println("Điểm GK: " + midtermScore + " | Điểm CK: " + finalScore
                         + " | Điểm BT: " + assignmentScore);
        System.out.printf("Điểm tổng kết: %.1f - Học lực: %s%n",
                          calculateFinalGrade(), getAcademicStatus());
    }
}
*/

// Các nhiệm vụ lớp StudentManager đang đảm nhận là quản lý thông tin sinh viên, môn học, kết quả học tập và in ra output
// => Extract ra Student và Course, StudentManager chỉ quản lý kết quả học tập và in output thôi
// Việc có TeachingAssistant gợi ý ta tạo 1 lớp cha (Person) để các lớp dưới kế thừa cho gọn code và dễ bảo trì

abstract class Person {
    protected String id;
    protected String name;

    public Person(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() { return id; }
    public String getName() { return name; }
}

class Student extends Person {
    private double gpa;

    public Student(String id, String name, double gpa) {
        super(id, name);
        this.gpa = gpa;
    }

    public double getGpa() { return gpa; }
}

class TeachingAssistant extends Person {
    public TeachingAssistant(String id, String name) {
        super(id, name);
    }
}

class Course {
    private String courseId;
    private String courseName;
    private int credits;

    public Course(String courseId, String courseName, int credits) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.credits = credits;
    }

    public String getCourseName() { return courseName; }
}

class StudentManager {
    private Student student;
    private Course course;
    private TeachingAssistant ta;

    private double assignmentScore;
    private double midtermScore;
    private double finalScore;

    public StudentManager(Student student, Course course, TeachingAssistant ta, double assignmentScore, double midtermScore, double finalScore) {
        this.student = student;
        this.course = course;
        this.ta = ta;
        this.assignmentScore = assignmentScore;
        this.midtermScore = midtermScore;
        this.finalScore = finalScore;
    }

    public double calculateFinalGrade() {
        return assignmentScore * 0.2 + midtermScore * 0.3 + finalScore * 0.5;
    }

    public void printTranscript() {
        System.out.println("Sinh vien: " + student.getName() + " [" + student.getId() + "]");
        System.out.println("Mon hoc: " + course.getCourseName());
        System.out.println("Tro giang phu trach: " + ta.getName());
        System.out.println("Diem BT: " + assignmentScore + " | GK: " + midtermScore + " | CK: " + finalScore);
        System.out.printf("Tong ket: %.1f\n", calculateFinalGrade());
    }
}

public class Main {
    public static void main(String[] args) {
        Student sv = new Student("2302xxxx", "Duong Dinh Duc Quang", 3.6);
        TeachingAssistant troGiang = new TeachingAssistant("TA001", "Nguyen Van A");
        Course monHoc = new Course("INT2204", "Lap trinh nang cao", 3);
        StudentManager manager = new StudentManager(sv, monHoc, troGiang, 9.0, 8.5, 9.5);

        manager.printTranscript();
    }
}