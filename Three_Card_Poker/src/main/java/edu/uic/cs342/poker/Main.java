package edu.uic.cs342.poker;

import edu.uic.cs342.poker.controller.GameController;
import edu.uic.cs342.poker.controller.ResultsController;
import edu.uic.cs342.poker.controller.RulesController;
import edu.uic.cs342.poker.service.GameService;
import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import edu.uic.cs342.poker.controller.WelcomeController;
import java.io.IOException;

public class Main extends Application {
    private GameService gameService=new GameService();
    private boolean darkTheme;
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                Main.class.getResource("/edu/uic/cs342/poker/fxml/welcome.fxml"));
        Parent root = loader.load();

        WelcomeController welcomeController=loader.getController();
        welcomeController.setStartGame(()->showGame(stage));
        welcomeController.setShowRules(()->showRules(stage));
        welcomeController.setExitGame(stage::close);

        welcomeController.setSwitchTheme(()->{
            if(darkTheme){
                darkTheme=false;
            }else{
                darkTheme=true;
            }
            switchTheme(stage.getScene());
        });

        Scene scene = new Scene(root, 1920, 1080);
        switchTheme(scene);
        stage.setTitle("Three Card Poker");
        stage.setScene(scene);
        stage.show();
    }

    private void showRules(Stage stage) {
        try {
            FXMLLoader loader = new FXMLLoader(Main.class.getResource("/edu/uic/cs342/poker/fxml/rules.fxml"));
            Parent root = loader.load();
            Scene welcomeScreen = stage.getScene();
            RulesController rulesController = loader.getController();
            rulesController.setGoBack(() -> stage.setScene((welcomeScreen)));

            Scene scene = new Scene(root, 1920, 1080);
            switchTheme(scene);
            stage.setScene(scene);
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }
    }

    private void showGame(Stage stage){
        try{
            FXMLLoader loader=new FXMLLoader(Main.class.getResource("/edu/uic/cs342/poker/fxml/game.fxml"));
            Parent root = loader.load();

            GameController gameController=loader.getController();
            gameController.setGameService(gameService);
            gameController.setShowResults(()->showResults(stage));

            Scene scene = new Scene(root, 1920, 1080);
            switchTheme(scene);
            stage.setScene(scene);
        }catch (IOException ioException){
            ioException.printStackTrace();
        }
    }

    private void showResults(Stage stage) {
        try{
            FXMLLoader loader=new FXMLLoader(Main.class.getResource("/edu/uic/cs342/poker/fxml/results.fxml"));
            Parent root = loader.load();

            ResultsController resultsController=loader.getController();
            resultsController.setGameService(gameService);

            resultsController.setNextRound(()->{
                gameService.startNextRound();
                showGame(stage);
            });
            Scene scene=new Scene(root,1920,1080);
            switchTheme(scene);
            stage.setScene(scene);
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    private void switchTheme(Scene scene){
        scene.getStylesheets().clear();

        if(darkTheme){
            scene.getStylesheets().add(Main.class.getResource("/edu/uic/cs342/poker/css/darkTheme.css").toExternalForm());
        }else{
            scene.getStylesheets().add(Main.class.getResource("/edu/uic/cs342/poker/css/style.css").toExternalForm());

        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
