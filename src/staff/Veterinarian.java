package staff;

import animal.Animal;
import animal.HealthStatus;
import care.CareRoutine;

public class Veterinarian implements ZooKeeper, CareRoutine{
    @Override
    public String getRole() {
        return "Veterinarian";
    }

    @Override
    public void perform(Animal animal){
        System.out.println("[VET] Осмотр животного (" + animal.getSpecies() + " " + animal.getName() + ")");

        HealthStatus status = animal.getHealthStatus();

        if (status == HealthStatus.PENDING){
            animal.setHealthStatus(HealthStatus.HEALTHY);
        }
        else if (status == HealthStatus.UNHEALTHY) {
            System.out.println("[VET] Животное нездорово. Провожу лечение...");
            animal.setHealthStatus(HealthStatus.HEALTHY);
            System.out.println("[VET] Лечение окончено.");
        }

    }

    public void performMedicalCheck(Animal animal) {
        perform(animal);
    }


}
