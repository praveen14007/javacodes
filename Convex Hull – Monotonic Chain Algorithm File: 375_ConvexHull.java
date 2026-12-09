import java.util.*;

public class ConvexHull {
    static class Point implements Comparable<Point> {
        long x, y;

        Point(long x, long y) {
            this.x = x;
            this.y = y;
        }

        public int compareTo(Point p) {
            int cmp = Long.compare(x, p.x);
            return cmp != 0 ? cmp : Long.compare(y, p.y);
        }

        public String toString() {
            return "(" + x + ", " + y + ")";
        }
    }

    static long cross(Point a, Point b, Point c) {
        return (b.x - a.x) * (c.y - a.y)
             - (b.y - a.y) * (c.x - a.x);
    }

    static List<Point> convexHull(Point[] points) {
        Arrays.sort(points);

        List<Point> p = new ArrayList<>();

        for (Point point : points) {
            if (p.isEmpty() ||
                p.get(p.size() - 1).x != point.x ||
                p.get(p.size() - 1).y != point.y) {
                p.add(point);
            }
        }

        if (p.size() <= 1) return p;

        List<Point> lower = new ArrayList<>();

        for (Point point : p) {
            while (lower.size() >= 2 &&
                   cross(lower.get(lower.size() - 2),
                         lower.get(lower.size() - 1),
                         point) <= 0) {
                lower.remove(lower.size() - 1);
            }

            lower.add(point);
        }

        List<Point> upper = new ArrayList<>();

        for (int i = p.size() - 1; i >= 0; i--) {
            Point point = p.get(i);

            while (upper.size() >= 2 &&
                   cross(upper.get(upper.size() - 2),
                         upper.get(upper.size() - 1),
                         point) <= 0) {
                upper.remove(upper.size() - 1);
            }

            upper.add(point);
        }

        lower.remove(lower.size() - 1);
        upper.remove(upper.size() - 1);

        lower.addAll(upper);
        return lower;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Point[] points = new Point[n];

        for (int i = 0; i < n; i++)
            points[i] = new Point(sc.nextLong(), sc.nextLong());

        List<Point> hull = convexHull(points);

        System.out.println("Convex Hull:");

        for (Point p : hull)
            System.out.println(p);
    }
}
