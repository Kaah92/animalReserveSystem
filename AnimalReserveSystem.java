package animalReserveSystem;

import animalReserveSystem.animals.*;

public class AnimalReserveSystem
{
    private static Animal[] animals;

    public static void main(String args[])
    {
        createAnimalArray();

        Menu menu = new Menu();
        menu.optionChoice();
    }

    private static void createAnimalArray() {
        Panda a1 = new Panda("Ailuropoda melanoleuca", 7);
        Panda a2 = new Panda("Ailuropoda melanoleuca", 9);
        Capybara a3 = new Capybara("Hydrochoerus hydrochaeris", 3);
        Capybara a4 = new Capybara("Hydrochoerus hydrochaeris", 5);
        Capybara a5 = new Capybara("Hydrochoerus hydrochaeris", 12);
        Capybara a6 = new Capybara("Hydrochoerus hydrochaeris", 10);
        Capybara a7 = new Capybara("Hydrochoerus hydrochaeris", 9);
        Macaw a8 = new Macaw("Anodorhynchus hyacinthinus", 7, 1.35);
        Macaw a9 = new Macaw("Anodorhynchus hyacinthinus", 5, 1.2);
        Zebra a10 = new Zebra("Equus quagga", 18);
        Zebra a11 = new Zebra("Equus quagga", 10);
        Zebra a12 = new Zebra("Equus quagga", 11);
        Zebra a13 = new Zebra("Equus quagga", 12);
        Rhino a14 = new Rhino("Diceros bicornis", 23);
        Rhino a15 = new Rhino("Diceros bicornis", 2);
        Rhino a16 = new Rhino("Diceros bicornis", 15);

        animals = new Animal[] {a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15, a16};
    }

    public static void printDescriptionOfEachAnimal() {
        for (int i = 0; i < animals.length; i++) {
            System.out.println("---------------------------------------------");
            System.out.printf("Animal %d\n", i + 1);
            System.out.println(animals[i].toString());
        }
    }

    public static void printAnimalQuantity() {
        System.out.println("Quantidade de animais existentes na reserva atualmente: " + animals.length);
    }

    public static void printAnimalTypes() {
        System.out.println("Atualmente existem 5 variedades de espécies: panda, capivara, arara, zebra e rinoceronte.");
    }

    public static void printAnimalsDiet() {
        System.out.println("Diets of the reserve animals:");

        for (Animal animal : animals) {
            System.out.println(animal.diet());
        }
    }

    public static void printAverageAge() {
        int sumAllAges = 0;

        for (Animal animal : animals) {
            sumAllAges += animal.getAge();
        }

        double averageAge = (double) sumAllAges / animals.length;

        System.out.printf("Média das idades de todos animais da reserva: %.2f\n", averageAge);
    }
}
