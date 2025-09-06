import java.util.Random;

public class ordenamientos {

    // Método para ordenar con Burbuja
    public static void burbuja(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = 0; j < array.length - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }

    // Método para ordenar con Selección
    public static void seleccion(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < array.length; j++) {
                if (array[j] < array[min]) {
                    min = j;
                }
            }
            int temp = array[min];
            array[min] = array[i];
            array[i] = temp;
        }
    }

    // Método para ordenar con Inserción
    public static void insercion(int[] array) {
        for (int i = 1; i < array.length; i++) {
            int key = array[i];
            int j = i - 1;

            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
        }
    }

    // Generar arreglo con 100 números aleatorios entre 1 y 100
    public static int[] generarArrayAleatorio() {
        int[] array = new int[100];
        Random rand = new Random();
        for (int i = 0; i < array.length; i++) {
            array[i] = rand.nextInt(100) + 1;
        }
        return array;
    }


    public static int[] copiarArray(int[] original) {
        int[] copia = new int[original.length];
        System.arraycopy(original, 0, copia, 0, original.length);
        return copia;
    }

    public static void main(String[] args) {

        int[] arrayOriginal = generarArrayAleatorio();

        int[] arrayBurbuja = copiarArray(arrayOriginal);
        int[] arraySeleccion = copiarArray(arrayOriginal);
        int[] arrayInsercion = copiarArray(arrayOriginal);

        long inicio, fin;

        // Burbuja
        inicio = System.nanoTime();
        burbuja(arrayBurbuja);
        fin = System.nanoTime();
        System.out.println("Tiempo de Burbuja: " + (fin - inicio) + " ns");

        // Selección
        inicio = System.nanoTime();
        seleccion(arraySeleccion);
        fin = System.nanoTime();
        System.out.println("Tiempo de Selección: " + (fin - inicio) + " ns");

        // Inserción
        inicio = System.nanoTime();
        insercion(arrayInsercion);
        fin = System.nanoTime();
        System.out.println("Tiempo de Inserción: " + (fin - inicio) + " ns");
    }
}