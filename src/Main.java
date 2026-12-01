import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LinkedList<Osoba> listaOsob = new LinkedList<>();
        Scanner scanner = new Scanner(System.in);

        boolean koniec = false;
        while (!koniec){
            System.out.println("MENU:");
            System.out.println("1. Wyswietlenie osob");
            System.out.println("2. Dopisanie osoby");
            System.out.println("3. Wyszukiwanie osoby po peselu");
            System.out.println("4. Koniec");
            System.out.print("Wybierz opcje: ");

            int opcja = scanner.nextInt();
            switch (opcja){
                case 1: break;
                case 2: break;
                case 3: break;
                case 4: koniec = true;
            }
        }
    }
}
