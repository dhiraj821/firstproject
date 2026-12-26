import java.io.*;

interface ISurfaceArea {
    double calcSurfaceArea();
}

interface IVolume {
    double calcVolume();
}

interface IShape extends ISurfaceArea, IVolume {
    String getShapeName();
    void displayDimensions();
    
    default void displayResults() {
        System.out.println("--- " + getShapeName() + " ---");
        displayDimensions();
        System.out.printf("Surface Area : %.2f\n", calcSurfaceArea());
        System.out.printf("Volume       : %.2f\n", calcVolume());
        System.out.println();
    }
}

class Cuboid implements IShape {
    private double length;
    private double width;
    private double height;

    public Cuboid(double length, double width, double height) {
        this.length = length;
        this.width = width;
        this.height = height;
    }

    public String getShapeName() { return "Cuboid"; }

    public void displayDimensions() {
        System.out.println("Length : " + length);
        System.out.println("Width  : " + width);
        System.out.println("Height : " + height);
    }

    public double calcSurfaceArea() {
        return 2 * (length * width + width * height + height * length);
    }

    public double calcVolume() {
        return length * width * height;
    }
}

class Sphere implements IShape {
    private double radius;

    public Sphere(double radius) {
        this.radius = radius;
    }

    public String getShapeName() { return "Sphere"; }

    public void displayDimensions() {
        System.out.println("Radius : " + radius);
    }

    public double calcSurfaceArea() {
        return 4 * Math.PI * Math.pow(radius, 2);
    }

    public double calcVolume() {
        return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3); 
    }
}

class Cylinder implements IShape {
    private double radius;
    private double height;

    public Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    public String getShapeName() { return "Cylinder"; }

    public void displayDimensions() {
        System.out.println("Radius : " + radius);
        System.out.println("Height : " + height);
    }

    public double calcSurfaceArea() {
        return 2 * Math.PI * radius * (radius + height);
    }

    public double calcVolume() {
        return Math.PI * Math.pow(radius, 2) * height;
    }
}

public class Lab7_interface {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("--------- Cuboid ----------");
        System.out.print("Enter Length: ");
        double length = Double.parseDouble(br.readLine());
        System.out.print("Enter Width: ");
        double width = Double.parseDouble(br.readLine());
        System.out.print("Enter Height: ");
        double height = Double.parseDouble(br.readLine());
        Cuboid shape1 = new Cuboid(length, width, height);
        shape1.displayResults();

        System.out.println("--------- Sphere ----------");
        System.out.print("Enter Radius: ");
        double radius = Double.parseDouble(br.readLine());
        Sphere shape2 = new Sphere(radius);
        shape2.displayResults();

        System.out.println("--------- Cylinder ----------");
        System.out.print("Enter Radius: ");
        radius = Double.parseDouble(br.readLine());
        System.out.print("Enter Height: ");
        height = Double.parseDouble(br.readLine());
        Cylinder shape3 = new Cylinder(radius, height);
        shape3.displayResults();
    }
}