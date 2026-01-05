package animal;

public class Parrot extends Animal{
    public Parrot(String name){
        super(name, "Попугай", "10:30");
    }

    @Override
    public String makeSound(){
        return "Squawk!";
    }
}
