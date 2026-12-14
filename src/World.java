public class World {
    private final int[][] grid;

    public World(int rows, int cols) {
        this.grid = new int[rows][cols];
        generateStarterWorld();
    }

    private void generateStarterWorld() {
        // TODO: Populate grid[r][c] using BlockType.pack(...)
        // Start simple (random blocks), then upgrade later if desired

        int exampleBlock = BlockType.pack(BlockType.TYPE_A, false, 0);
    }
}