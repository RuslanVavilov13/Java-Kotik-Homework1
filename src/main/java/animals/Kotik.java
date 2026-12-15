package animals;

public class Kotik {
    private String name;
    private String voice;
    private int satiety;
    private double weight;

    private static int count;
    private static final int METHODS = 5;


    public Kotik() {
        count++;

    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    public String getVoice() {
        return voice;
    }

    public int getSatiety() {
        return satiety;
    }

    public static int getCount() {
        return count;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setVoice(String voice) {
        this.voice = voice;
    }

    public void setSatiety(int satiety) {
        this.satiety = satiety;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public Kotik(String name, String voice, int satiety, double weight) {
        this.name = name;
        this.voice = voice;
        this.satiety = satiety;
        this.weight = weight;
        count++;


    }

    public boolean play() {
        if (satiety > 0) {
            satiety--;
            System.out.println("Котик поиграл");
            return true;
        } else {
            satiety = 0;
            System.out.println("Котик просит есть");
            return false;
        }

    }

    public boolean sleep() {
        if (satiety > 0) {
            satiety--;
            System.out.println("Котик поспал");
            return true;
        } else {
            System.out.println("Котик просит есть");
            return false;
        }

    }

    public boolean wash() {
        if (satiety > 0) {
            satiety--;
            System.out.println("Котик помылся");
            return true;
        } else {
            System.out.println("Котик просит есть");
            return false;
        }

    }

    public boolean walk() {
        if (satiety > 0) {
            satiety--;
            System.out.println("Котик погулял");
            return true;
        } else {
            System.out.println("Котик просит есть");
            return false;
        }

    }

    public boolean hunt() {
        if (satiety > 0) {
            satiety--;
            System.out.println("Котик поохотился");
            return true;
        } else {
            System.out.println("Котик просит есть");
            return false;
        }

    }

    public void eat(int amount) {
        satiety += amount;
    }

    public void eat(int amount, String nameEat) {
        satiety += amount;
        System.out.println("Котик съел" + " " + nameEat);
    }

    public void eat() {
        eat(3, "Рыба");
    }

    public String[] liveAnotherDay() {
        String[] actions = new String[24];

        for (int i = 0; i < 24; i++) {
            int number = (int) (Math.random() * METHODS);

            switch (number) {
                case 0:
                    if (!play()) {
                        eat();
                        actions[i] = i + " - ел";
                    } else {
                        actions[i] = i + " - играл";
                    }
                    break;
                case 1:
                    if (!sleep()) {
                        eat();
                        actions[i] = i + " - ел";
                    } else {
                        actions[i] = i + " - спал";
                    }
                    break;
                case 2:
                    if (!wash()) {
                        eat();
                        actions[i] = i + " - ел";
                    } else {
                        actions[i] = i + " - умывался";
                    }
                    break;
                case 3:
                    if (!hunt()) {
                        eat();
                        actions[i] = i + " - ел";
                    } else {
                        actions[i] = i + " - охотился";
                    }
                    break;
                case 4:
                    if (!walk()) {
                        eat();
                        actions[i] = i + " - ел";
                    } else {
                        actions[i] = i + " - гулял";
                    }
                    break;
            }
        }
                     return actions;
    }

}
