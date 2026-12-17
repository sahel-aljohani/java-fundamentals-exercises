/**
 * Polymorphism: one Shape array holds different shapes, and each
 * shape runs its own version of calculateArea().
 */
public class ShapesPolymorphism {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[3];
        shapes[0] = new Circle(5);
        shapes[1] = new Rectangle(4, 6);
        shapes[2] = new Rectangle(4, 7);

        // The call is the same, but the result depends on the real object type
        for (int i = 0; i < shapes.length; i++) {
            shapes[i].calculateArea();
        }
    }
}

class Shape {
    void calculateArea() {
        System.out.println("Unknown shape");
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    void calculateArea() {
        System.out.println("Circle area: " + (Math.PI * radius * radius));
    }
}

class Rectangle extends Shape {
    private double width, height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    void calculateArea() {
        System.out.println("Rectangle area: " + (width * height));
    }
}
