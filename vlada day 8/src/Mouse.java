public class Mouse extends Animal {
    private String name;
    public Mouse(int age, String health, String name) {
        super (age, health);
        this.name = name;
    }
    public String getName() {
        return name;
    }
}
