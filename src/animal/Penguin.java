package animal;

public class Penguin extends Animal {
    public Penguin(String name){
        super(name, "Пингвин", "6:50, 17:25");
    }

    @Override
    public String makeSound(){
        return "Pi!";
    }
}
