/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package lk.ijse.vidanagetransportservice;

import java.io.IOException;
import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author sherodh ayuru
 */
public class vidanagetransportservice  extends  Application {
    
    private static Scene scene;

    @Override
    public void start(Stage stage) throws Exception {
        scene=new Scene(LoadFxml("login"),1000,600);
        stage.setScene(scene);
        stage.show();
    }
    public static Parent LoadFxml(String fxml) throws IOException{
        FXMLLoader fxmlloader =
                new FXMLLoader(vidanagetransportservice.class.getResource
        ("/views/"+fxml+".fxml"));
        return fxmlloader.load();
    }
    
    public static void main(String[] args) {
        launch();
    }
    
}
