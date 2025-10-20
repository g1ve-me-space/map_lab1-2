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

    public int findMin() {
        int min = numbers[0];
        for (int num : numbers) {
            if (num < min) {
                min = num;
            }
        }
        return min;
    }

    public int findMaxSum() {
        int total = 0;
        for (int num : numbers) {
            total += num;
        }
        return total - findMin();
    }

    public int findMinSum() {
        int total = 0;
        for (int num : numbers) {
            total += num;
        }
        return total - findMax();
    }
}
