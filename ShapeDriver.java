package vu.shapeHierarchy;

public class ShapeDriver {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[4];

        try {
            // Valid shapes
            shapes[0] = new Circle("Red", true, 5.0);
            shapes[1] = new Rectangle("Blue", false, 4.0, 6.0);
            shapes[2] = new Triangle("Green", true, 3.0, 4.0, 5.0);

            // This will throw an exception - invalid triangle
            shapes[3] = new Triangle(1.0, 2.0, 5.0);

        } catch (InvalidShapeException e) {
            System.out.println("Error creating shape: " + e.getMessage());
            // Fill the invalid spot with a default shape
            try {
                shapes[3] = new Circle("Gray", false, 1.0);
            } catch (InvalidShapeException ex) {
                System.out.println("Error creating shape: " + ex.getMessage());
            }
        }

        // Print all shapes
        System.out.println("=== ALL SHAPES ===");
        for (Shape shape : shapes) {
            if (shape != null) {
                System.out.println(shape);
            }
        }

        // Print areas
        System.out.println("\n=== AREAS (via printAreas) ===");
        printAreas(shapes);

        // Find and print largest shape
        System.out.println("\n=== LARGEST SHAPE ===");
        Shape largest = largest(shapes);
        if (largest != null) {
            System.out.println("Largest shape: " + largest);
        }
    }

    public static void printAreas(Shape[] shapes) {
        for (Shape shape : shapes) {
            if (shape != null) {
                System.out.println("Area: " + shape.getArea());
            }
        }
    }

    public static Shape largest(Shape[] shapes) {
        if (shapes == null || shapes.length == 0) {
            return null;
        }

        Shape largest = null;
        double maxArea = Double.NEGATIVE_INFINITY;

        for (Shape shape : shapes) {
            if (shape != null) {
                double area = shape.getArea();
                if (area > maxArea) {
                    maxArea = area;
                    largest = shape;
                }
            }
        }
        return largest;
    }
}