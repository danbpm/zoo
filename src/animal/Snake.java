package animal;

public class Snake extends Animal{
    public Snake(String name){
        super(name, "Змея", "9:00, 13:00, 18:00");
    }

    @Override
    public String makeSound(){
        return "Hiss!";
    }
}
