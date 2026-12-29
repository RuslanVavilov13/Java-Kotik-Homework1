package animals;

public class Lion extends Carnivorous implements Run, Voice {
    public void run() {
        System.out.println("Лев бегает");
    }
    public String getVoice() {
        return "Ррр";
    }
}
