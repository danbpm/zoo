package staff;

import animal.Animal;
import care.CareRoutine;

public class Cleaner implements ZooKeeper, CareRoutine {
    @Override
    public String getRole(){
        return "Cleaner";
    }

    @Override
    public void perform(Animal animal) {
        System.out.println("[CLEAN] Уборка вольера животного " +
                "(" + animal.getSpecies() + " " + animal.getName() + ")");
    }

    public void clean(Animal animal) {
        perform(animal);
    }

}
