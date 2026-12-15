package org.musichub.com;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.net.URL;

public class FxmlLoader extends Application {

    private static Stage currentStage;

    @Override
    public void start(Stage primaryStage) throws Exception {
        Stage stage;
        FXMLLoader fxmlLoader = new FXMLLoader(FxmlLoader.class.getResource("/fxml/HomepageStudent.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage = primaryStage;
        stage.setTitle("MusicHub");
        stage.setResizable(false);
        stage.setScene(scene);
        setStage(stage);
        stage.show();
    }

    private static void setStage(Stage stage){
        currentStage = stage;
    }

    @SuppressWarnings("java:S7467")
    public static FXMLLoader setPage(String fileName){

        URL fileURL = FxmlLoader.class.getResource(fileName + ".fxml");

        FXMLLoader loader = new FXMLLoader(fileURL);

        try {
            Parent root = loader.load();
            Scene scene = new Scene(root, 600, 400);
            currentStage.setScene(scene);
            return loader;
        }catch (Exception e) {
            //not handled
        }
        return loader;
    }

    public static void main(String[] args) {
        launch();
    }

}