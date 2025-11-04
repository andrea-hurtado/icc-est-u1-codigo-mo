import java.util.Scanner;
public class View {

    private final Scanner scanner;

    public View(){
        System.out.println("Metodos Ordenamiento");
        scanner = new Scanner(System.in);
    }

    public void showMenu(){
        System.out.println("\n--Menú Métodos");
        System.out.println("1-> Merge Sort");
        System.out.println("2-> Quick Sort");
        System.out.println("3-> Salir");
    }

    public int inputOption(int max){
        int option = -1;
        while (true){
            if(scanner.hasNextInt()){
            //si ingreso un numero
            option = scanner.nextInt();
            if  (option >= 1 && option <= max)
                break;
        } else {
            scanner.next();
        }
        System.out.println("Opcion Invalida, ingrese otra vez: ");
        }
        return option;

    }
    
    public void showPasosMenu(){
        System.out.println("-Quiere ver los pasos del menu-");
        System.out.println("1-> Si");
        System.out.println("2-> No");
        System.err.print("Seleccione la opción: ");

    }

}
