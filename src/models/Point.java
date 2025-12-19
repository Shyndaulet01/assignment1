package models;

public class Point {
    private double x;
    private double y;
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }
    public double distance(Point dest) {
        return Math.sqrt((dest.x-this.x)*(dest.x-this.x)+(dest.y-this.y)*(dest.y-this.y));
    }
        public String toString() {
            return "("+x+", "+y+ ")" ;
        }

    }


