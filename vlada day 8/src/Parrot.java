public class Parrot extends Animal {
    private String name;
    public Parrot (int age, String health, String name) {
        super(age, health);
        this.name = name;
    }
    public String getName() {
        return name;
    }
}
