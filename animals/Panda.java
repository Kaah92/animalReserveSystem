package animalReserveSystem.animals;

public class Panda extends Animal
{
    public Panda(String species, int age) {
        super(species, age);
    }

    @Override
    public String diet() {
        return "Panda primarily eats bamboo.";
    }
}
