package animalReserveSystem;

import java.util.Scanner;

public class Menu
{
    public void showMenu() {
        System.out.println("\n    ------------------------------------------------------------------------");
        System.out.println("    |                                                                      |");
        System.out.println("    |    Escolha as opções disponíveis digitando seu número:               |");
        System.out.println("    |                                                                      |");
        System.out.println("    |        1 - Impressão das descrições de cada animal da reserva;       |");
        System.out.println("    |        2 - Quantidade de animais na reserva;                         |");
        System.out.println("    |        3 - Impressão dos diferentes tipos de dietas existentes;      |");
        System.out.println("    |        4 - Impressão da média das idades de todos os animais;        |");
        System.out.println("    |        5 - Encerrar programa;                                        |");
        System.out.println("    |                                                                      |");
        System.out.println("    ------------------------------------------------------------------------");
    }

    public void optionChoice()
    {
        showMenu();

        Scanner std = new Scanner(System.in);
        int choicedOption = std.nextInt();

        while (choicedOption != 5)
        {
            System.out.print("Choiced option: ");

            switch (choicedOption)
            {
                case 1 -> {
                    System.out.println("Print of the descriptions of each animal in the reserve.");
                    AnimalReserveSystem.printDescriptionOfEachAnimal();
                }
                case 2 -> {
                    System.out.println("Number of animals in the reserve.");
                    AnimalReserveSystem.printAnimalQuantity();
                }
                case 3 -> {
                    System.out.println("Print of the different types of diets available.");
                    AnimalReserveSystem.printAnimalsDiet();
                }
                case 4 -> {
                    System.out.println("Print of the average age of all the animals.");
                    AnimalReserveSystem.printAverageAge();
                }
            }
            showMenu();
            choicedOption = std.nextInt();
        }
        System.out.println("Choiced option: End program.");
        System.out.println("\nClosing program...");
    }
}
