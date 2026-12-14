/**
 *
 * TODO:
 * 1. Rename the enum constants below (e.g., SAND/STONE, HIDDEN/FLAGGED, WATER/SHIP).
 * 2. Rename and/or add more bit fields (VALUE_A, FLAG_A, etc.) to match your README.md bit map.
 * 3. Update the pack() method to combine all fields into a single 32-bit int.
 * 4. Add getter methods for all bit fields and setter methods for fields that are mutable (changable)
 */
public enum BlockType {

    // TODO: Replace these with your own tile types and ASCII symbols or image names
    EMPTY('.'),
    TYPE_A('#'),
    TYPE_B('~'),
    TYPE_C('*');

    public final char symbol;

    BlockType(char symbol) {
        this.symbol = symbol;
    }

    // =========================================================================
    // 32-BIT LAYOUT CONSTANTS (Match these to your README.md key!)
    // =========================================================================
    // Bits 0–3 (4 bits): A numeric property (0–15) — e.g., light, hits, adjacent mines
    private static final int VALUE_SHIFT = 0;
    private static final int VALUE_MASK  = 0b1111;

    // Bit 4 (1 bit): A true/false flag (0–1) — e.g., waterlogged, isMine, isHit
    private static final int FLAG_SHIFT  = 4;
    private static final int FLAG_MASK   = 0b1;

    // Bits 5–7 (3 bits): The BlockType enum index (0–7)
    private static final int TYPE_SHIFT  = 5;
    private static final int TYPE_MASK   = 0b111;

    // Bits 8–31: Unused (add more fields here!)

    /**
     * Packs all per-cell properties into a single 32-bit int.
     */
    public static int pack(BlockType type, boolean flag, int value) {
        //TODO
        return -1;
    }

    public static BlockType getType(int cell) {
        //TODO
        return null;
    }

    public static int setType(int cell, BlockType newType) {
        //TODO
        return -1;
    }
}