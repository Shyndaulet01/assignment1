import models.Point;
import models.Shape;

import java.io.*;
import java.util.Scanner;
import java.util.Random;
import java.io.File;
import java.util.Scanner;


public class MyApplication {
    public static void main(String[] args) throws FileNotFoundException {
    File file = new File("C:\\Users\\User\\OneDrive - Astana IT University\\OOP A.Khaimuldin\\OOP\\test\\assignment1\\src\\source");

    Scanner sc = new Scanner(file);
    Shape shape = new Shape();

    while (sc.hasNext()) {
        double x = sc.nextDouble();
        double y = sc.nextDouble();

        Point point = new Point(x, y);
        shape.addPoint(point);
    }

    System.out.println("Периметр:"+shape.calculatePerimeter());
    System.out.println("Средняя сторона: "+shape.getAverageSide());
    System.out.println("самая длинная сторона:"+shape.getLongestSide());
    System.out.println("Самая короткая сторона: "+shape.getShortestSide());

    }
}
