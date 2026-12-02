import java.util.ArrayList;
import java.util.Arrays;

/******************************************************************************
 *  FastCollinearPoints.java                          *** STUDENT FILE ***
 *
 *  Finds every maximal line segment that connects 4 or more points, using
 *  a sorting-based algorithm that is much faster than brute force.
 *
 *  THE IDEA
 *  Given a point p, decide whether p is part of a set of 4 or more
 *  collinear points:
 *    1. Think of p as the origin.
 *    2. For each other point q, find the slope it makes with p.
 *    3. Sort the other points by the slope they make with p.
 *    4. Check whether any 3 or more ADJACENT points in the sorted order
 *       have equal slopes with p. If so, those points together with p
 *       are collinear.
 *  Repeat for every point p.
 *
 *  REQUIREMENTS
 *  - Include each MAXIMAL line segment exactly once. If 5 points are on a
 *    segment in the order p -> q -> r -> s -> t, include either p -> t or
 *    t -> p (but not both), and do not include sub-segments such as p -> s
 *    or q -> t.
 *  - Unlike BruteCollinearPoints, the input MAY contain 5 or more
 *    collinear points.
 *  - Throw an IllegalArgumentException if the argument to the constructor
 *    is null, if any point in the array is null, or if the argument
 *    contains a repeated point.
 *  - Do NOT mutate the array passed to the constructor. Make a copy.
 *  - segments() must not let the caller change your data (return a copy).
 *
 *  PERFORMANCE
 *  - Time proportional to n^2 log n in the worst case.
 *  - Space proportional to n plus the number of segments returned.
 *
 *  HINT: Arrays.sort() is STABLE for arrays of objects. If you sort the
 *  points by natural order (compareTo) first, and then by slope, the points
 *  with equal slopes stay in natural order. That makes it easy to find a
 *  segment's endpoints and to avoid adding the same segment more than once.
 *
 *  You may only use these methods on Point: compareTo(), slopeTo(),
 *  slopeOrder(), and toString(). You may use java.util.Arrays and
 *  java.util.ArrayList.
 ******************************************************************************/
public class FastCollinearPoints {

    // TODO: add your instance variables here
    private ArrayList<LineSegment> found;

    public FastCollinearPoints(Point[] points) {
        // TODO
        if(points==null)
            throw new IllegalArgumentException();

        int a = points.length;

        Point[] copy = new Point[a];
        for(int i=0; i<a; i++){
            if(points[i]==null)
                throw new IllegalArgumentException();
            copy[i]=points[i];

        }
        Arrays.sort(copy);

        for(int i=0; i<a-1; i++){
            if(copy[i].compareTo(copy[i+1])==0)
                throw new IllegalArgumentException();
        }
        found = new ArrayList<>();
        for(int i=0; i<a-3; i++){
            Point p= copy[i];
            Point[] copy2 = Arrays.copyOf(copy,a);

            Arrays.sort(copy2, p.slopeOrder());

            double slop=p.slopeTo(copy2[1]);
            int run=1;
            Point end=null;
            for(int j = 2; j<a; j++){
                double slop2 = p.slopeTo(copy2[j]);
                if(slop==slop2)
                    run++;
                else{
                    if(run>=3&&p.compareTo(copy2[j-run])<0)
                        found.add(new LineSegment(p, copy2[j-1]));
                    slop=slop2;
                    run=1;
                }

            }
            if(run>=3&&p.compareTo(copy2[a-run])<0)
                found.add(new LineSegment(p, copy2[a-1]));
        }
    }

    /**
     * Returns the number of line segments.
     */
    public int numberOfSegments() {
        // TODO: replace this line with your code
        return found.size();
    }

    /**
     * Returns the line segments, each one exactly once.
     */
    public LineSegment[] segments() {
        // TODO: replace this line with your code
        return found.toArray(new LineSegment[0]);
    }
}
