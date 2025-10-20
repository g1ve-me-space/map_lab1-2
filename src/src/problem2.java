public class problem2 {

    private int[] numbers;

    public problem2(int[] numbers) {
        this.numbers = numbers;
    }

    public int findMax() {
        int max = numbers[0];
        for (int num : numbers) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }


}
