public class QuickSort {

    public QuickSort(){

    }
    
    public static void quickSort(int[] numeros, boolean pasos){
        quickSortRecursivo(numeros, 0, numeros.length - 1, pasos);
    }

    private static void quickSortRecursivo(int[] numeros, int low, int high, boolean pasos){
        if (low < high) {
            int pi = partition(numeros, low, high);

            if (pasos) {
                System.out.print("Pasos: ");
                printArray(numeros);
            }            
            quickSortRecursivo(numeros, low, pi - 1, pasos);
            quickSortRecursivo(numeros, pi + 1, high, pasos);            
        }
    }

    private static int partition(int[] numeros, int low, int high){        
        int pivot = numeros[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (numeros[j] < pivot) {
                i++;
                int temp = numeros[i];
                numeros[i] = numeros[j];
                numeros[j] = temp;
            }
        }
        
        int temp = numeros[i + 1];
        numeros[i + 1] = numeros[high];
        numeros[high] = temp;

        return i + 1;

    }

    public static void printArray(int[] numeros){
        System.out.print("[");
        for (int i = 0; i < numeros.length; i++) {
            if (i == numeros.length - 1) {
                System.out.print(numeros[i]);     
            }else{
                System.out.print(numeros[i] + ",");
            }        
        }
        System.out.println("]");    
    }
}
