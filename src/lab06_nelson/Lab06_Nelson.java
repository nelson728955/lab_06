package lab06_nelson;


import javafx.application.Application;
import javafx.stage.Stage;


public class Lab06_Nelson extends Application {
    
 public static void main(String[] args) {
     
    launch(args);
 }

 @Override
 public void start(Stage primaryStage) {
  
  Task01 task01 = new Task01();
  Task02 task02 = new Task02();
  task01.start(primaryStage);
//  task02.start(primaryStage);
 }
}

