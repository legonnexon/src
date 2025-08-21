import java.util.Scanner;

public class App {
    private final static Scanner scanner = new Scanner(System.in);
    private final static PetMachine petMachine = new PetMachine();

    public static void main(String[] args) throws Exception {

        var opt = -1;
        
        do 
        {
            System.out.println("========================");
            System.out.println("1 - Dar banho no pet");
            System.out.println("2 - Abastecer agua");
            System.out.println("3 - Abastecer shampoo");
            System.out.println("4 - Verificar nivel da agua");
            System.out.println("5 - Verificar nivel do shampoo");
            System.out.println("6 - Verificar se tem pet no banho");
            System.out.println("7 - Colocar pet na maquina");
            System.out.println("8 - Retirar pet da maquina");
            System.out.println("9 - limpar maquina");
            System.out.println("0 - sair");
            System.out.println("========================");

            opt = scanner.nextInt();

            switch (opt) {
                case 7:
                    setPetMachine();
                    break;
            
                default:
                    break;
            }
        } while (opt != 0);
    }

    public static void setPetMachine() {
        System.out.println("Informe o nome do pet");
        var name = scanner.next();
        var pet = new Pet(name);

        petMachine.setPet(pet);
    }
}
