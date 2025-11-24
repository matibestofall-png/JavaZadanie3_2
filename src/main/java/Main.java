import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Podaj rozmiar kwadratu: ");
        int size = Integer.parseInt(sc.nextLine().trim());

        System.out.print("Podaj znak do rysowania (np. *): ");
        String znak = sc.nextLine();
        if (znak.isEmpty()) znak = "*";
        char c = znak.charAt(0);

        
        for (int i = 0; i < size; i++) {

            
            if (i == 0 || i == size - 1) {
                for (int j = 0; j < size; j++) {
                    System.out.print(c);
                }
            } 
            else { 
                
                System.out.print(c); 
                for (int j = 0; j < size - 2; j++) {
                    System.out.print(' ');
                }
                System.out.print(c); 
            }

            System.out.println();
        }

        sc.close();
    }
}
