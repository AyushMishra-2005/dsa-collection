import java.util.*;
public class NearestCar {
    static class point implements Comparable<point>{
        int x;
        int y;
        int dist;
        public point(int x, int y, int dist){
            this.x = x;
            this.y = y;
            this.dist = dist;
        }

        @Override
        public int compareTo(point p2){
            return this.dist - p2.dist;
        }
    }
    public static void main(String[] args) {
        int[][] cars = {{-2,4},{3,3},{5,-1}};
        int k = 2;
        PriorityQueue<point> pnt = new PriorityQueue<>();
        for(int i = 0; i<cars.length; i++){
            int distance = (int)Math.sqrt(Math.pow(cars[i][0], 2) + Math.pow(cars[i][1], 2)); 
            pnt.add(new point(cars[i][0], cars[i][1], distance));
        }

        for(int i = 0; i<k; i++){
            point curr = pnt.remove();
            System.out.println("x:"+curr.x+" y:"+curr.y+" dist:"+curr.dist);
        }
    }
}







































