package models;

import java.util.ArrayList;

public class Shape {
    private ArrayList<Point> points = new ArrayList<>();
    public void addPoint(Point p) {
        points.add(p);
    }
    public double calculatePerimeter() {
        double sum=0;
        for(int i=0; i<points.size(); i++) {
            Point current = points.get(i);
            Point next = points.get((i+1) % points.size());
            sum += current.distance(next);
        }
        return sum;
    }
    public double getAverageSide() {
        if (points.size()==0) return 0;
        return calculatePerimeter()/points.size();
    }
    public double getLongestSide(){
        double max=0;
        for(int i=0; i<points.size(); i++) {
            Point current=points.get(i);
            Point next =points.get((i+1)%points.size());
            double d=current.distance(next);
            if(d>max){
                max=d;
            }
        }
        return max;
    }
    public double getShortestSide() {
        if (points.size()==0) return 0;
        double min=Double.MAX_VALUE;
        for (int i=0; i<points.size(); i++) {
            Point current = points.get(i);
            Point next = points.get((i+1)%points.size());
            double d =current.distance(next);
            if (d<min) {
                min=d;
            }
        }
        return min;
    }
}