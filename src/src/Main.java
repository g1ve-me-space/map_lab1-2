public class Main {
    public static void main(String[] args) {

        int[] array = {4, 8, 3, 10, 17};
        problem2 ops = new problem2(array);

        System.out.println("array auswertung:");
        System.out.println("max zahl: " + ops.findMax());
        System.out.println("min zahl: " + ops.findMin());
        System.out.println("max summe: " + ops.findMaxSum());
        System.out.println("min summe: " + ops.findMinSum());
    }
}
