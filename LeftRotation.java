public class LeftRotation {
    public static int[] rotateLeft(int d, int[] arr) {
        int n = arr.length;
        int[] rotated = new int[n];
        for (int i = 0; i < n; i++) {
            rotated[i] = arr[(i + d) % n];
        }
        return rotated;
    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int d = 2;
        int[] result = rotateLeft(d, arr);
        for (int num : result) {
            System.out.print(num + " ");
        }
    }

}
