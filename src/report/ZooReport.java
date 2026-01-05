package report;
import animal.Animal;

import java.util.List;

public class ZooReport {
    public void printSummary(List<Animal> animals){
        System.out.println("\n=== ОТЧЕТ ЗООПАРКА ===");
        System.out.println("Количество животных: " + animals.size());
        for (Animal animal : animals) {
            System.out.println(animal);
        }
    }
}
