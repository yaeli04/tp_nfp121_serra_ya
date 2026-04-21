package question1;

public class TestFormes {
    public static void main(String[] args) {
        Square square = new Square();
        Circle circle = new Circle();
        Triangle triangle = new Triangle();
    
        square.makeVisible();
        circle.makeVisible();
        triangle.makeVisible();

        circle.moveRight();
        square.moveLeft();
        triangle.moveUp();

        System.out.println("circle: diameter = " + circle.getDiameter() + ", xPosition = " + circle.getXPosition() + ", yPosition = " + circle.getYPosition() + ", color = " + circle.getColor() + ", isVisible = " + circle.getIsVisible()
    );
        System.out.println("square: size = " + square.getSize() + ", xPosition = " + square.getXPosition() + ", yPosition = " + square.getYPosition() + ", color = " + square.getColor() + ", isVisible = " + square.getIsVisible()
    );
        System.out.println("triangle: height = " + triangle.getHeight() + ", width = " + triangle.getWidth() + ", xPosition = " + triangle.getXPosition() + ", yPosition = " + triangle.getYPosition() + ", color = " + triangle.getColor() + ", isVisible = " + triangle.getIsVisible()
    );      

    }
}
