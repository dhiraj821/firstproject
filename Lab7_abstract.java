import java.io.*;

abstract class Shape {
    protected String shapeName;

    public Shape(String name) {
        this.shapeName = name;
    }

    abstract void displayDimensions();
    abstract double calcSurfaceArea();
    abstract double calcVolume();
    
    public void displayResults() {
        System.out.println("--- " + shapeName + " ---");
        displayDimensions();
        System.out.printf("Surface Area : %.2f\n", calcSurfaceArea());
        System.out.printf("Volume       : %.2f\n", calcVolume());
        System.out.println();
    }
}

class Cuboid extends Shape {
    private double length;
    private double width;
    private double height;

    public Cuboid(double length, double width, double height) {
        super("Cuboid");
        this.length = length;
        this.width = width;
        this.height = height;
    }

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

class Sphere extends Shape {
    private double radius;

    public Sphere(double radius) {
        super("Sphere");
        this.radius = radius;
    }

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

class Cylinder extends Shape {
    private double radius;
    private double height;

    public Cylinder(double radius, double height) {
        super("Cylinder");
        this.radius = radius;
        this.height = height;
    }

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

public class Lab7_abstract {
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