import animals.*;
import employee.Worker;
import food.Grass;
import food.Meat;

public class Zoo {
    public static void main (String [] args) {
        Lion lion = new Lion();
        Rabbit rabbit = new Rabbit();
        Meat meat = new Meat();
        Grass grass = new Grass();
        Worker worker = new Worker();
        worker.feed(lion,meat);
        worker.feed(lion, grass);
        System.out.println(lion.getSatiety());
        worker.feed(rabbit,grass);
        worker.feed(rabbit, meat);
        System.out.println(rabbit.getSatiety());
        System.out.println(worker.getVoice(lion));
        Fish fish = new Fish();
        Swim[] pond = createPond();
        for (int i = 0; i < 2; i++) {
            pond[i].swim();

        }



    }

    public static Swim[] createPond(){
        Swim[] pond = new Swim[2];
        pond[0] = new Fish();
        pond[1] = new Duck();
        return pond;



    }
}
