package www;

public class Main {
    public static void main(String[] args) {
        Student student = new Student("Azida", 18, false, "Object-Oriented Programming", 30, "S123");
        Employee employee = new Employee("Azat", 39, true, "IT Dept", 10);

        Human humanRef = student;
        IStudy studyRef = student;
        IWork workRef = employee;
        IStudy employeeStudyRef = employee;

        student.introduce();
        student.attendClass();
        student.submitAssignment();
        student.showStudentId();

        employee.introduce();
        employee.performWork();
        employee.attendMeeting();
        employee.attendClass();
        employee.submitAssignment();
    }
}
