public class Bunny extends Animal {
    private String name;
    public Bunny(int age, String health, String name) {
        super (age, health);
        this.name = name;
    }
    public String getName() {
        return name;
    }
}