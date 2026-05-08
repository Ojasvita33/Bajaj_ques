public class RunnerUpScore {
    public static int getRunnerUp(int[] arr) {
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
        for (int num : arr) {
            if (num > max) {
                secondMax = max;
                max = num;
            } else if (num > secondMax && num != max) {
                secondMax = num;
            }
        }
        return secondMax;
    }
    public static void main(String[] args) {
        int[] arr = {3, 1, 4, 1, 5};
        System.out.println(getRunnerUp(arr));
    }

}
