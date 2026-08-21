public class FloodFillAlgorithm {

    public static int[][] floodFill(int[][] image, int sr, int sc, int newColor) {
        // Get the original color of the starting pixel
        int originalColor = image[sr][sc];
        
        // OPTIMIZATION: If the original color is already the same as newColor,
        // no changes are needed. This prevents infinite recursion loops.
        if (originalColor != newColor) {
            dfs(image, sr, sc, originalColor, newColor);
        }
        
        return image;
    }

    private static void dfs(int[][] image, int r, int c, int originalColor, int newColor) {
        // Base Case: Check for out-of-bound indices
        if (r < 0 || r >= image.length || c < 0 || c >= image[0].length) {
            return;
        }
        
        // Base Case: Skip if the current pixel does not match the original color
        if (image[r][c] != originalColor) {
            return;
        }

        // Change the color of the current pixel
        image[r][c] = newColor;

        // Recursively visit all 4 directional neighbors
        dfs(image, r - 1, c, originalColor, newColor); // Up
        dfs(image, r + 1, c, originalColor, newColor); // Down
        dfs(image, r, c - 1, originalColor, newColor); // Left
        dfs(image, r, c + 1, originalColor, newColor); // Right
    }

    // Helper method to print the matrix nicely
    public static void printImage(int[][] image) {
        for (int[] row : image) {
            for (int pixel : row) {
                System.out.print(pixel + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        // Example grid (0s, 1s, and 2s representing different colors)
        int[][] image = {
            {1, 1, 1},
            {1, 1, 0},
            {1, 0, 1}
        };

        int sr = 1;       // Starting Row
        int sc = 1;       // Starting Column
        int newColor = 2; // Color to fill

        System.out.println("Original Image:");
        printImage(image);

        int[][] result = floodFill(image, sr, sc, newColor);

        System.out.println("\nImage after Flood Fill:");
        printImage(result);
    }
}
