import java.util.Arrays;
import java.util.List;

import animal.Lion;
import animal.Penguin;
import animal.Snake;
import animal.Parrot;
import staff.Veterinarian;
import staff.Feeder;
import staff.Cleaner;
import staff.SecurityGuard;
import care.CareRoutine;
import service.AnimalCareService;
import report.ZooReport;



public class Main {
    public static void main(String[] args) {
        // Базовый набор сотрудников для ухода
        List<CareRoutine> standardCare = Arrays.asList(
                new Veterinarian(),
                new Feeder(),
                new Cleaner()
        );

        AnimalCareService careService = new AnimalCareService(standardCare);

        // Приём животных
        careService.admitAnimal(new Lion("Симба"));

        careService.admitAnimal(new Parrot("Кеша"));

        careService.admitAnimal(new Snake("Каа"));

        // Ежедневный уход
        careService.performDailyCareForAll();

        new ZooReport().printSummary(careService.getAllAnimals());

        // Добавим новое животное в зоопарк

        System.out.println("\n" + "=".repeat(70));
        System.out.println("ДЕМОНСТРАЦИЯ: добавим новое животное -- Пингвин");
        System.out.println("=".repeat(70));

        careService.admitAnimal(new Penguin("Шкипер"));

        careService.performDailyCareForAll();

        new ZooReport().printSummary(careService.getAllAnimals());



        // ДЕМОНСТРАЦИЯ РАСШИРЕНИЯ
        System.out.println("\n" + "=".repeat(70));
        System.out.println("ДЕМОНСТРАЦИЯ: добавление нового сотрудника -- Охранник");
        System.out.println("=".repeat(70));

        List<CareRoutine> enhancedCare = Arrays.asList(
                new Veterinarian(),
                new Feeder(),
                new Cleaner(),
                new SecurityGuard()
        );

        AnimalCareService enhancedCareService = new AnimalCareService(enhancedCare);

        enhancedCareService.admitAnimal(new Lion("Муфаса"));

        enhancedCareService.performDailyCareForAll();

        new ZooReport().printSummary(enhancedCareService.getAllAnimals());
    }
}
