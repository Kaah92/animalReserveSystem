package animalReserveSystem.animals;

public class Animal
{
    private String species;
    private int age;

    public Animal(String species, int age) {
        this.species = species;
        this.age = age;
    }

    public String diet() {
        return "Tipo da dieta do animal.";
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String toString() {
        return "Species: " + getSpecies() + "\nAge: " + getAge() + "\nDiet: " + diet();
    }
}
