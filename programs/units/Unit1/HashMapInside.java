public class HashMapInside {
    public static void main(String[] args) {
        int capacity = 16;                          // default number of buckets
        int[] keys = {97, 102, 108, 118};
        for (int k : keys) {
            int h = Integer.valueOf(k).hashCode();  // for Integer, hashCode() = the value
            int spread = h ^ (h >>> 16);            // HashMap mixes high bits into low bits
            int index = spread & (capacity - 1);    // same as spread % 16, but faster
            System.out.println("key " + k + " -> hash " + h + " -> bucket " + index);
        }
        System.out.println("resize threshold = 16 * 0.75 = " + (int) (16 * 0.75) + " entries");
    }
}
