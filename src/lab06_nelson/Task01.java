package lab06_nelson;


import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Circle;

public class Task01 extends Application
 {
 @Override
 public void start(Stage primaryStage)
 {
 // Constants for the scene size
 final double SCENE_WIDTH = 520.0;
 final double SCENE_HEIGHT = 520.0;

 // Constants for each square's XY coordinates
 final int X1 = 10, Y1 = 10; // Square #1
 final int X2 = 60, Y2 = 60; // Square #1
 final int X3 = 110, Y3 = 110; // Square #3

 // Constants for each square's width and height
 final int WIDTH1 = 500, HEIGHT1 = 500; // Square #1
 final int WIDTH2 = 400, HEIGHT2 = 400; // Square #2
 final int WIDTH3 = 300, HEIGHT3 = 300; // Square #3

 // Constants for the circle's geometry
 final int CENTER_X = 260, CENTER_Y = 260, RADIUS = 150; 
 
 
 // Create square #1 here. Set its stroke color to black
 // and set its fill color to null.
 Rectangle sqr1 = new Rectangle();
 sqr1.setX(X1);
 sqr1.setY(Y1);
 sqr1.setWidth(WIDTH1);
 sqr1.setHeight(HEIGHT1);
 sqr1.setStroke(Color.BLACK);
 sqr1.setFill(null);

// Create square #2 here. Set its stroke color to black
// and set its fill color to null.
 Rectangle sqr2 = new Rectangle();
 sqr2.setX(X2);
 sqr2.setY(Y2);
 sqr2.setWidth(WIDTH2);
 sqr2.setHeight(HEIGHT2);
 sqr2.setStroke(Color.BLACK);
 sqr2.setFill(null);

 // Create square #3 here. Set its stroke color to black
 // and set its fill color to null.
 Rectangle sqr3 = new Rectangle();
 sqr3.setX(X3);
 sqr3.setY(Y3);
 sqr3.setWidth(WIDTH3);
 sqr3.setHeight(HEIGHT3);
 sqr3.setStroke(Color.BLACK);
 sqr3.setFill(null);

 // Create the diagonal lines here.
Line line1 = new Line(X1, Y1, X3, Y3);
Line line2 = new Line(X1 + WIDTH1, Y1, X3 + WIDTH3, Y3);
Line line3 = new Line(X1, Y1 + HEIGHT1, X3, Y3 + HEIGHT3);
Line line4 = new Line(X1 + WIDTH1, Y1 + HEIGHT1, X3 + WIDTH3, Y3 + HEIGHT3);

// Create the circle here.
Circle circle = new Circle();
circle.setCenterX(CENTER_X);
circle.setCenterY(CENTER_Y);
circle.setRadius(RADIUS);
circle.setFill(Color.BLACK);

 // Add the nodes to a Pane here.
 Pane root = new Pane(sqr1, sqr2, sqr3, line1, line2, line3, line4, circle);
 
 

 // Create a Scene with the Pane as the root node,
 Scene scene = new Scene(root, SCENE_WIDTH, SCENE_HEIGHT);
 // and display it here.
 primaryStage.setScene(scene);
 primaryStage.show();
 }
 }
