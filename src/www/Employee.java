package www;

public class Employee extends Human implements IWork, IStudy {
    private String workPlace;
    private float experience;
    public static String companyName = "MT Group";

    public Employee(String name, int age, boolean isMale,
                    String workPlace, float experience) {
        super(name, age, isMale);
        this.workPlace = workPlace;
        this.experience = experience;
    }

    // Геттеры/сеттеры
    public String getWorkPlace() { return workPlace; }
    public void setWorkPlace(String workPlace) { this.workPlace = workPlace; }
    public float getExperience() { return experience; }
    public void setExperience(float experience) { this.experience = experience; }

    @Override
    public String getRole() { return "Employee"; }

    // Методы IWork
    @Override
    public void performWork() {
        System.out.println(name + " is working at " + workPlace);
    }

    @Override
    public void attendMeeting() {
        System.out.println(name + " is attending a meeting");
    }

    // Методы IStudy
    @Override
    public void attendClass() {
        System.out.println(name + " is attending a professional training class");
    }

    @Override
    public void submitAssignment() {
        System.out.println(name + " has submitted a work report");
    }
}

