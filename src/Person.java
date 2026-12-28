public class Person {
    private static int idGenerator = 1;
    protected int id;
    private String name = "Unknown";
    private int age;

    public Person() {
        this("Unknown", 0);
    }

    public Person(String name, int age) {
        id = idGenerator++;
        setName(name);
        setAge(age);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public final void setName(String name) {
        if (hasText(name)) {
            this.name = name.strip();
        }
    }

    public final void setAge(int age) {
        if (age >= 0 && age <= 120) {
            this.age = age;
        }
    }

    static boolean hasText(String text) {
        return text != null && !text.isBlank();
    }

    public void displayInfo() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Person #" + id + " | " + name + " | age " + age;
    }
}
