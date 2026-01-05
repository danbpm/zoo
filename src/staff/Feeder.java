package staff;

import care.CareRoutine;
import animal.Animal;


public class Feeder implements ZooKeeper, CareRoutine {
    @Override
    public String getRole(){
        return "Feeder";
    }

    @Override
    public void perform(Animal animal) {
        if (!animal.isHealthyForFeeding()){
            System.out.println("[FEED] Не могу покормить животное без подтверждения его здравия. " +
                    "(" + animal.getSpecies() + " " + animal.getName() + ")");
            return;
        }
        System.out.println("[FEED] Кормление животного " + " (" + animal.getSpecies() + " " + animal.getName() + ")" +
                " в " + animal.getFeedingSchedule());
    }

    public void feed(Animal animal) {
        perform(animal);
    }


}
