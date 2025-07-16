//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Pet {
    private String name;
    private int age;
    private String type;
    private double weight;
    private int ID;

    Pet(String name, int age, String type, double weight, int ID) {
        this.name = name;
        this.age = age;
        this.type = type;
        this.weight = weight;
        this.ID = ID;
    }

    public int getAge() {
        return this.age;
    }

    public String getType() {
        return this.type;
    }

    public void setName(String newName) {
        this.name = newName;
    }

    public double getWeight() {
        return this.weight;
    }

    public void generateID() {
        String letter = this.type.substring(0, 1);
        char c = letter.charAt(0);
        String letter1 = this.name.substring(0, 1);
        char c1 = letter1.charAt(0);
        this.ID = c + c1 + age;
    }

    public void feed(int food) {
        this.weight = this.weight + (double) food;
    }

    public int getID() {
        return this.ID;
    }

    public String getName() {
    return this.name;
}
        public boolean equals(Pet pet) {
     return (pet.getName().equals(this.name) && (pet.getAge() == this.age) && (pet.getType().equals(this.type) &&
             (pet.getWeight() = this.weight) && (pet.getID() == this.ID)));
        }
        public String capitalizeType() {
        return this.type.substring (0, 1).toUpperCase() + this.type.substring(1);
        }
    public String convertNameToUpperCase(){
        return this.name.toUpperCase();
    }
    public static void main(String[] args) {
        Pet parrot1 = new Pet("Lime", 3,  "parrot",  1.2);
        parrot1.generateID();
        System.out.println("Initial ID of parrot1 is: " + parrot1.getID());
        System.out.printf("Initial weight is: %.2f", parrot1.getWeight());
        parrot1.feed(5);
        System.out.printf("Final weight is %.2f /n", parrot1.getWeight());
        System.out.println(parrot1.capitalizeType());;
        parrot1.generateID();
        System.out.println("Final ID of parrot1 is" + parrot1.getID());
        System.out.println(parrot1.convertNameToUpperCase());



        Pet parrot2 = new Pet ("Lime, "parrot", 1.2, 0)c
        Pet parrot3 = new Pet("lime", 3, "parrot", 1.2, 0)
        System.out.println(parrot2.equals(parrot3));
    }
    }
