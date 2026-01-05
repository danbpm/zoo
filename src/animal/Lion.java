package animal;

public class Lion extends Animal {
    public Lion(String name) {
        super(name, "Лев", "09:00, 17:00");
    }

    @Override
    public String makeSound() {
        return "Roar!";
    }
}
