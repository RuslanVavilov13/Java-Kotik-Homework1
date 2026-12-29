package animals;

import food.Food;
import food.Grass;

public abstract class Herbivore extends Animal{

    @Override
    public void eat(Food food){
        if (food instanceof Grass){
            System.out.println("Травоядное есть траву");
        setSatiety(getSatiety() + food.getEnergy());}
        else {
            System.out.println("Травоядное не ест такую еду");
        }



    }
    }

