package lab06_nelson;


import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class Task02 extends Application
 {
 public static void main(String[] args)
 {
 launch(args);
 }

 @Override
 public void start(Stage primaryStage) {
  
     Rectangle grass = new Rectangle(700,100);
     grass.setX(0);
     grass.setY(600);
     grass.setFill(Color.GREEN);
     
     Rectangle base = new Rectangle(300, 300);
     base.setX(200);
     base.setY(300);
     base.setFill(Color.LIGHTGRAY);
     base.setStroke(Color.BLACK);
     
     Rectangle lawn = new Rectangle(300, 20);
     lawn.setX(200);
     lawn.setY(600);
     lawn.setFill(Color.BEIGE);
     
     Rectangle door = new Rectangle(75, 135);
     door.setX(325);
     door.setY(465);
     door.setFill(Color.MAROON);
     
     Rectangle window1 = new Rectangle(66, 66);
     window1.setX(230);
     window1.setY(390);
     window1.setFill(Color.SKYBLUE);
     
     Rectangle window2 = new Rectangle(66, 66);
     window2.setX(415);
     window2.setY(390);
     window2.setFill(Color.SKYBLUE);
     
     Line wx1 = new Line(230, 423, 295, 423);
     Line wy1 = new Line(263, 390, 263, 456);
     
     Line wx2 = new Line(415, 423, 480, 423);
     Line wy2 = new Line(448, 390, 448, 456);
     
     Polygon roof = new Polygon(200, 300, 500, 300, 350, 150);
     roof.setFill(Color.RED);
     
     Rectangle chimenea = new Rectangle(35, 90);
     chimenea.setX(310);
     chimenea.setY(190);
     chimenea.setFill(Color.GRAY);
     
     Circle sun = new Circle();
     sun.setCenterX(630);
     sun.setCenterY(70);
     sun.setRadius(50);
     sun.setFill(Color.YELLOW);
     
     Line sunRay1 = new Line(590, 70, 550, 10);
     sunRay1.setStroke(Color.YELLOW); 
     Line sunRay2 = new Line(590, 70, 550, 120);
     sunRay2.setStroke(Color.YELLOW);
     Line sunRay3 = new Line(630, 120, 700, 120);
     sunRay3.setStroke(Color.YELLOW);
     
     Pane root = new Pane(grass, base, lawn, door, window1, window2, wx1, wy1, wx2, wy2, roof, chimenea, sun, sunRay1, sunRay2, sunRay3);
     Scene scene = new Scene(root, 700, 700);
     primaryStage.setScene(scene);
     primaryStage.show();
 }
}
