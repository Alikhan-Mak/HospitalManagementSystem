public class Person {
    protected int id;
    private String name = "Unknown";
    private int age;
    private static int idGenerator = 1;

    public Person() {
        id = idGenerator++;
    }

    public Person(String name, int age) {
        id = idGenerator++;
        setName(name);
        setAge(age);
    }

    public int getAge() {
        return age;
    }
    public int getId(){
        return id;
    }
    public String getName() {
        return name;
    }

    public boolean setAge(int age) {
        if (age < 0 || age > 120) return false;
        this.age = age;
        return true;
    }

    public boolean setName(String name) {
        if (name == null || name.isBlank()) return false;
        this.name = name;
        return true;
    }

    @Override
    public String toString(){
        return "Id: " + id + ", Name: " + name + ", Age: " + age;
    }

    public void displayInfo(){
        System.out.println(this);
    }
}
