public class Main {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        imprimirArray(arr, 0);
    }

    static void imprimirArray(int[] arr, int indice) {
        if (indice >= arr.length) {
            return;
        }
        System.out.println(arr[indice]);
        imprimirArray(arr, indice + 1);
    }
}
