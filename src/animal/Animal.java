package animal;

public abstract class Animal {
    private final String name;
    private final String species;
    private final String feedingSchedule;
    private HealthStatus healthStatus = HealthStatus.PENDING;

    public Animal(String name, String species, String feedingSchedule) {
        this.name = name;
        this.species = species;
        this.feedingSchedule = feedingSchedule;

        System.out.println("Создан объект класса Animal.");
        System.out.println(this);

    }

    public String getName() { return name; }
    public String getSpecies() { return species; }
    public String getFeedingSchedule() { return feedingSchedule; }
    public HealthStatus getHealthStatus() { return healthStatus; }

    public void setHealthStatus(HealthStatus status) {
        this.healthStatus = status;
    }

    public boolean isHealthyForFeeding() {
        return healthStatus == HealthStatus.HEALTHY;
    }

    @Override
    public String toString(){
        return "Кличка: " + name + "\tВид: " + species + "\tСтатус здоровья: " + healthStatus.getStatus() +
                "\tРасписание кормления: " + feedingSchedule;
    }

    public abstract String makeSound();
}
