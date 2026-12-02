import java.util.*;

public class EqualsHashCode {
    static class Point {                       // no equals/hashCode
        int x, y;
        Point(int x, int y) { this.x = x; this.y = y; }
    }
    static class GoodPoint {                   // equals + hashCode overridden
        int x, y;
        GoodPoint(int x, int y) { this.x = x; this.y = y; }
        @Override public boolean equals(Object o) {
            if (!(o instanceof GoodPoint p)) return false;
            return x == p.x && y == p.y;
        }
        @Override public int hashCode() { return Objects.hash(x, y); }
    }
    record RecPoint(int x, int y) {}           // a record gets both for free

    public static void main(String[] args) {
        Set<Point> s1 = new HashSet<>();
        s1.add(new Point(1, 2)); s1.add(new Point(1, 2));
        Set<GoodPoint> s2 = new HashSet<>();
        s2.add(new GoodPoint(1, 2)); s2.add(new GoodPoint(1, 2));
        Set<RecPoint> s3 = new HashSet<>();
        s3.add(new RecPoint(1, 2)); s3.add(new RecPoint(1, 2));
        System.out.println("Point     set size = " + s1.size() + "   <- duplicate kept!");
        System.out.println("GoodPoint set size = " + s2.size());
        System.out.println("RecPoint  set size = " + s3.size());
    }
}
