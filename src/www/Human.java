package www;

public abstract class Human {
    protected String name;
    protected int age;
    protected boolean isMale;

    public Human(String name, int age, boolean isMale) {
        this.name = name;
        this.age = age;
        this.isMale = isMale;
    }

    public void introduce() {
        System.out.println("Hello, my name is " + name);
    }

    public abstract String getRole();
}
