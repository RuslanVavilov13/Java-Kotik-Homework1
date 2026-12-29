package animals;

public class Duck extends Herbivore implements Swim, Fly, Run {
    public void run() {
        System.out.println("Утка бегает");
    }
    public void fly() {
        System.out.println("Утка летает");
    }
    public void swim() {
        System.out.println("Утка плавает");
    }
}
