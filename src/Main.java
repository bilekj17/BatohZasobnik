import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Batoh b = new Batoh();
        b.addPredmet(new Predmet("nuž", "zbraň", 50));
        b.addPredmet(new Predmet("whisky", "lektvar", 1000));
        b.addPredmet(new Predmet("slivovice", "zbraň", 1));

        String vstup = "";

        while (!vstup.equals("0")) {
            System.out.println("Zadej 1 pro přídání do batohu");
            System.out.println("Zadej 2 pro odebrání z batohu");
            System.out.println("Zadej 3 pro vypsání všeho");
            System.out.println("Zadej 4 pro akouknutí do batohu");
            System.out.println("Zadej 5 pro vypsání podle typu");
            System.out.println("Zadej 0 pro ukončení programu");
            vstup = in.nextLine();

            switch (vstup){
                case "1":
                    System.out.println("Zadej název předmětu: ");
                    String nazev = in.nextLine();
                    System.out.println("Zadej typ předmětu: ");
                    String typ = in.nextLine();
                    System.out.println("Zadej hodnotu předmětu");
                    int hodnotu = in.nextInt();
                    b.addPredmet(new Predmet(nazev, typ, hodnotu));
                    break;
                case "2":
                    b.removePredmet();
                    break;
                case "3":
                    b.printAll();
                    break;
                case "4":
                    b.printFirst();
                    break;
                case "5":
                    b.vyhledaniTypu();
                    break;
                case "0":
                    break;
                default:
            }
        }
    }
}