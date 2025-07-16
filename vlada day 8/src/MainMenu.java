import java.util.scanner;
public class MainMenu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PetHospital hospital = new PetHospital();
        System.out.println("Choose the data Structure");
        System.out.println("Choose the data structure");
        System.out.println("1 Stack");
        System.out.println("2 Queue");
        System.out.println("3 LinkedList");
        System.out.println("4 ArrayList");
        String input = scanner.nextLine();
        if (input.equals("1")) {
            Bunny bunny1 = new Bunny (3, "good", "Mark");
            Bunny bunny2 = new Bunny (5, "bad", "Max");
            Parrot parrot1 = new Parrot (1, "good", "Lilly");
            Mouse mouse1 = new Mouse (1, "good", "Cherry");
            hospital.addPetStack(bunny1);
            hospital.addPetStack(bunny2);
            hospital.addPetStack(parrot1);
            hospital.addPetStack(mouse1);
        }
    }

}
