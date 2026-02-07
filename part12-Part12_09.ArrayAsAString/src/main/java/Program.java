public class Program {

    public static void main(String[] args) {
        // Test your method here
        int[][] matrix = {
            {3, 2, 7, 6},
            {2, 4, 1, 0},
            {3, 2, 1, 0}
        };
        System.out.println(arrayAsString(matrix));
    }
   
    public static String arrayAsString(int[][] array) {
        String string = "";
        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[row].length; col++) {
                string = string + array[row][col];
            }
            string = string + "\n";
        }
        return string;
    }
}