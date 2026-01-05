package staff;

import animal.Animal;
import care.CareRoutine;

public class SecurityGuard implements CareRoutine, ZooKeeper{
    @Override
    public String getRole(){
        return "SecurityGuard";
    }

    @Override
    public void perform(Animal animal) {
        System.out.println("[SEC] Патрулирование вольера (" + animal.getSpecies() + " " + animal.getName() + ")");
    }
}
