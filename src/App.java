public class App {
    public static void main(String[] args) throws Exception {
        View view = new View();

        int[] numeros = new int[] {5, 10, 20, 2, 40, 33, 7, 22, 4, 39, 1 };
        System.out.println("Estudiante: Andrea Hurtado");


        while (true){
            view.showMenu();
            int option = view.inputOption(3);
            //inputOption da opciones
            
            if (option == 3) {
                System.out.println("Adios");
                break; 
            }
  
            view.showPasosMenu();
            int pasos = view.inputOption(2);
            
            switch (option) {
                case 1:                  
                    System.out.println("Método Merge Sort");
                    System.out.print("=== ORDEN ORIGINAL === ");
                    MergeSort.printArray(numeros);
                    System.out.println("-- MERGE SORT --");
                    MergeSort.mergeSort(numeros, pasos == 1);
                    System.out.println("Resultado final: ");
                    MergeSort.printArray(numeros);
                    break;

                case 2:                    
                    System.out.println("Método Quick Sort");
                    System.out.print("=== ORDEN ORIGINAL ===");
                    QuickSort.printArray(numeros);
                    System.out.println("-- QUICK SORT --");
                    QuickSort.quickSort(numeros, pasos == 1);
                    System.out.print("Resulado final: ");
                    QuickSort.printArray(numeros);
                    break;
    
                default:
                    System.out.println("Opcion invalida");
                    break;
            }
        }
    }
}
