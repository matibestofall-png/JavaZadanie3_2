import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Podaj wysokość / rozmiar: ");
        int size = Integer.parseInt(sc.nextLine().trim());

        System.out.print("Podaj znak rysowania (np. *): ");
        String znak = sc.nextLine();
        if (znak.isEmpty()) znak = "*";
        char c = znak.charAt(0);
       
        for (int i = 0; i < size; i++) {
            if (i == 0 || i == size - 1) {
                for (int j = 0; j < size; j++) System.out.print(c);
            } else {
                System.out.print(c);
                for (int j = 0; j < size - 2; j++) System.out.print(' ');
                System.out.print(c);
            }
            System.out.println();
        }

    
       for (int i = 1; i <= size; i++) {
             for (int s = 0; s < size - i; s++) System.out.print(' ');
             for (int x = 0; x < i; x++) System.out.print(c);
           System.out.println();
        }
       
                
        for (int i = 1; i <= size; i++) {

            for (int s = 0; s < size - i; s++) System.out.print(' ');

            System.out.print(c);

            if (i > 1 && i < size) {
                for (int s = 0; s < i - 2; s++) System.out.print(' ');
                System.out.print(c); 
            }

            if (i == size) {
                for (int s = 0; s < i - 1; s++) System.out.print(c);
            }

            System.out.println();
        }
            
        sc.close();
    }
}
