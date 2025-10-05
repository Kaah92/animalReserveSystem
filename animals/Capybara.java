package animalReserveSystem.animals;

public class Capybara extends Animal
{
    public Capybara(String species, int age) {
        super(species, age);
    }

    @Override
    public String diet() {
        return "Capybara primarily eats aquatic plants.";
    }
}
