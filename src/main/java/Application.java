import animals.Kotik;


public class Application {
    public static void main(String[] args){
        Kotik cat1 = new Kotik("Барсик", "Мяу", 5, 4.5);
        Kotik cat2 = new Kotik();
        cat2.setName("Мурзик");
        cat2.setVoice("Мяу-мяу");
        cat2.setSatiety(4);
        cat2.setWeight(3);
        String[] actions = cat1.liveAnotherDay();
        for (String action : actions){
            System.out.println(action);
        }
        System.out.println(compareVoice(cat1, cat2));
        System.out.println(cat1.getName());
        System.out.println(cat1.getWeight());
        System.out.println(Kotik.getCount());

    }
    public static boolean compareVoice(Kotik cat1, Kotik cat2) {
    return cat1.getVoice().equals(cat2.getVoice());
    }


    }


