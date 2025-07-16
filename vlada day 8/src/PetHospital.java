import java.util.Iterator;
import java.util.ArrayList;
import java.util.Stack;
import java.util.Queue;
import java.util.*;
public class PetHospital {
    private ArrayList<Animal> arrayList;
    private LinkedList<Animal> linkedList;
    private Stack<Animal> stack;
    private Queue<Animal> queue;
    PetHospital() {
        arrayList = new ArrayList<>();
        linkedList = new LinkedList<>();
        stack = new Stack<>();
        queue = new LinkedList<>();
    }
    public void addPetStack(Animal pet) {
        stack.push(pet);
    }
    public void addPetQueue(Animal pet) {
        queue.add(pet);
    }
    public void addPetArrayList(Animal pet) {
        arrayList.add(pet);
    }
    public void addPetArrayLinkedList(Animal pet) {
        linkedList.add(pet);
    }
    public void removePetStack(){
        stack.pop();
    }
    public void removePetQueue() {
        queue.remove();
    }
    public void removePetLinkedList(Animal pet) {
        linkedList.remove(pet);
    }
    public void removePetArrayList(Animal pet) {
        arrayList.remove(pet);
    }
    private void printStack() {
        Iterator<Animal> it = stack.iterator();
        while(it.hasNext()) {
            Animal animal = it.next();
            if (animal instanceof Bunny) {
                Bunny bunny = (Bunny) animal;
                System.out.println("Bunny: " + bunny.getName());
            } else if (animal instanceof Parrot) {
                Parrot parrot = (Parrot) animal;
                System.out.println("Parrot: " + parrot.getName());
            } else if (animal instanceof Mouse) {
                Mouse mouse = (Mouse) animal;
                System.out.println("Mouse: " + mouse.getName());
            }
        }
    }
    private void printQueue() {
        for (Animal anima: queue) {
            if (animal instanceof Bunny) {
                Bunny bunny = (Bunny) animal;
                System.out.println("Bunny: " + bunny.getName());
            } else if (animal instanceof Parrot) {
                Parrot parrot = (Parrot) animal;
                System.out.println("Parrot: " + parrot.getName());
            } else if (animal instanceof Mouse) {
                Mouse mouse = (Mouse) animal;
                System.out.println("Mouse: " + mouse.getName());
            }
        }
    }
}
