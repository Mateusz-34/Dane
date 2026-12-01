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
                case 1:
                    for (int i = 0; i < listaOsob.size(); i++){
                        System.out.println(listaOsob.get(i));
                    }
                    break;
                case 2:
                    System.out.println("Wprowadz dane osoby: ");
                    System.out.print("ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("IMIE: ");
                    String imie = scanner.nextLine();
                    System.out.print("NAZWISKO: ");
                    String nazwisko = scanner.nextLine();
                    System.out.print("PESEL: ");
                    String pesel = scanner.nextLine();

                    Osoba osoba = new Osoba(id, imie, nazwisko, pesel);
                    listaOsob.add(osoba);
                    break;
                case 3:
                    System.out.print("Podaj pesel: ");
                    String szukanyPesel = scanner.nextLine();

                    for (int i = 0; i < listaOsob.size(); i++){
                        if (szukanyPesel.equals(listaOsob.get(i).getPesel())){
                            System.out.println(listaOsob.get(i));
                        }
                    }
                    break;
                case 4: koniec = true;
            }
        }
    }
}
