import java.util.Scanner;

public class casadomo {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
    
        boolean submenullum = false;
        boolean llumencesa = false;
        boolean persianapujada = false;
        boolean roombaences = false;
        boolean temperatura = false;
        boolean exit = false;


    while (!exit) {
            System.out.println("Benvingut");
            System.out.println("1. Control llums");
            System.out.println("2. Control persianes");
            System.out.println("3. Controlar Roomba");
            System.out.println("4. Controlar temperatura");
            System.out.println("5. Sortir");
            int opcio1 = scanner.nextInt();
            switch (opcio1) {
            case 1:
                while (submenullum)
                System.out.println("1. Comprobar que las llums estan ensesas");
                System.out.println("2. Apagar o encendre les llums");
                System.out.println("3. Control lluminositat");
                
                int opcio2 = scanner.nextInt();
                switch (opcio2) {
                    case 1
                if (llumencesa = true) {
                    System.out.println("La llum esta encesa.");
                else
                    System.out.println("La llum esta apagada.");
                break;
                                        }
                    case 2
                if (llumencesa) {
                    System.out.println("Has encès la llum.");
                else
                    System.out.println("Has apagat la llum.");
                                        }
                break;
                    case 3
                    System.out.println("Posa la lluminositat que tu volguis.");
                break;
                                }                                       
            case 2:
                persianapujada = !persianapujada;
                if (persianapujada)
                    System.out.println("La persiana esta pujada.");
                else
                    System.out.println("La persiana esta baixada.");
                break;

            case 3:
                roombaences = !roombaences;
                if (roombaences)
                    System.out.println("La Roomba esta encesa.");
                else
                    System.out.println("La Roomba esta apagada.");
                break;

            case 4:
                temperatura = !temperatura;
                if (temperatura)
                    System.out.println("El control de temperatura està activat.");
                else
                    System.out.println("El control de temperatura està desactivat.");
                break;

                case 5:
                    System.out.println("Sortint del programa...");
                    scanner.close();
                    return;
                }
             scanner.close();
    }
    }
}
