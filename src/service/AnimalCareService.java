package service;

import java.util.ArrayList;
import java.util.List;

import animal.Animal;
import care.CareRoutine;

public class AnimalCareService {
    private final List<Animal> zooAnimals = new ArrayList<>();
    private final List<CareRoutine> careRoutines;


    public AnimalCareService(List<CareRoutine> careRoutines){
        this.careRoutines = careRoutines;
    }

    public void admitAnimal(Animal animal){
        System.out.println("-".repeat(70));
        System.out.println("Добавляем новое животное в зоопарк. " + "(" + animal.getSpecies() +
                " " + animal.getName() + ")");
        performCareRoutines(animal);
        zooAnimals.add(animal);
        System.out.println("--- Животное добавлено в зоопарк. " + "(" + animal.getSpecies() +
                " " + animal.getName() + ")" + " ---");
    }


    public void performDailyCareForAll() {
        System.out.println("=".repeat(20) + "ЕЖЕДНЕВНЫЙ УХОД ЗА ЖИВОТНЫМИ" + "=".repeat(20));
        for (Animal animal : zooAnimals){
            System.out.println("---Ежедневный уход за " + animal.getName() + "---");
            performCareRoutines(animal);
        }
    }

    public void performCareRoutines(Animal animal){
        for (CareRoutine routine : careRoutines){
            routine.perform(animal);
        }
    }

    public List<Animal> getAllAnimals(){
        return zooAnimals;
    }

}
