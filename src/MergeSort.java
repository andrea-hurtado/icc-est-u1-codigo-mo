public class MergeSort {

    public MergeSort(){

    }

    public static void mergeSort(int[] numeros, boolean pasos){
        mergeSortRecursivo(numeros, 0, numeros.length - 1, pasos);

    }

    private static void mergeSortRecursivo(int[] numeros, int left, int right, boolean pasos) {
        if (left < right) {
            int mid = (left + right) / 2;

            mergeSortRecursivo(numeros, left, mid, pasos);
            mergeSortRecursivo(numeros, mid + 1, right, pasos);
            merge(numeros, left, mid, right);

            if (pasos) {
                System.out.print("Paso:");
                printArray(numeros);
            }
        }
    }

    private static void merge(int[] numeros, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

            
        for (int i = 0; i < n1; i++)
            L[i] = numeros[left + i];
        for (int j = 0; j < n2; j++)
            R[j] = numeros[mid + 1 + j];

        int i = 0, j = 0, k = left;

            
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                numeros[k] = L[i];
                i++;
            } else {
                numeros[k] = R[j];
                j++;
            }
            k++;
        }
            
        while (i < n1) {
            numeros[k] = L[i];
            i++;
            k++;
        }

        while (j < n2) {
            numeros[k] = R[j];
            j++;
            k++;
        }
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
