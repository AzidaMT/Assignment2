package www;

public final class Student extends Human implements IStudy {
    private String program;
    private float creditsCompleted;
    private final String studentId;

    public Student(String name, int age, boolean isMale,
                   String program, float creditsCompleted, String studentId) {
        super(name, age, isMale);
        this.program = program;
        this.creditsCompleted = creditsCompleted;
        this.studentId = studentId;
    }

    public String getProgram() { return program; }
    public void setProgram(String program) { this.program = program; }
    public float getCreditsCompleted() { return creditsCompleted; }
    public void setCreditsCompleted(float creditsCompleted) { this.creditsCompleted = creditsCompleted; }

    @Override
    public String getRole() { return "Student"; }

    @Override
    public void attendClass() {
        System.out.println(name + " is attending class in " + program);
    }

    @Override
    public void submitAssignment() {
        System.out.println(name + " has submitted an assignment");
    }

    public final void showStudentId() {
        System.out.println("Student ID: " + studentId);
    }
}
