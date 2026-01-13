import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


/**
 * This class for Starter upper and initating a form that takes in ideas.
 *
 * @author Abid Khan
 * @version 1.0
 */

//I worked on the homework assignment alone, using only course materials.
// i used oracle and stuff for documentation research and usage for my program.


public class StarterUpper extends Application {
    private List<StartUpIdea> ideaList = new ArrayList<>();

    /**
     * a void method thats neccessary to set the initial stage that the form builds on.
     *
     * @param stage sets the stage/program for the form.
     *
     */
    public void start(Stage stage) {
        stage.setTitle("Problem Ideation Form");
        Label label = new Label("A.K");
        VBox root = new VBox(10);
        label.setStyle("-fx-effect: dropshadow(gaussian, #0fffff, 10, 0.5, 0, 0);");
        label.setAlignment(Pos.TOP_CENTER);
        root.getChildren().add(label);

        image(root);
        Label problemLabel = new Label("What is the problem?");
        TextField problemField = new TextField();

        Label targetLabel = new Label("Who is the target customer?");
        TextField targetField = new TextField();

        Label needLabel = new Label("How badly does the customer NEED this problem fixed (1-10)?");
        TextField needField = new TextField();

        Label peopleLabel = new Label("How many people do you know who might experience this problem?");
        TextField peopleField = new TextField();

        Label marketLabel = new Label("How big is the target market?");

        TextField marketField = new TextField();

        Label competitorsLabel = new Label("Who are the competitors/existing solutions?");
        TextField competitorsField = new TextField();
        root.getChildren().addAll(problemLabel, problemField, targetLabel, targetField, needLabel, needField);
        root.getChildren().addAll(peopleLabel, peopleField, marketLabel, marketField);
        root.getChildren().addAll(competitorsLabel, competitorsField);
        root.setAlignment(Pos.CENTER);
        Button sort = new Button("Sort");
        sort.setOnAction(new EventHandler<ActionEvent>() {  //inner class

            public void handle(ActionEvent e) {
                if (!ideaList.isEmpty()) {
                    Collections.sort(ideaList);
                    signalAlert("Sorted Ideas");
                } else {

                    signalAlert("Error: No ideas to sort.");
                }
            }
        });
        root.getChildren().add(sort);

        Button add = new Button("Add");
        add.setOnAction(e -> { //lambda function
            try {
                //My string conversion so that I can use the conditional statements to check if fields are empty.
                String problem = problemField.getText();
                String target = targetField.getText();
                String needString = needField.getText();
                String peopleString = peopleField.getText();
                String marketString = marketField.getText();
                String comp = competitorsField.getText();

                int need = Integer.parseInt(needField.getText());
                int people = Integer.parseInt(peopleField.getText());
                int martket = Integer.parseInt(marketField.getText());

                boolean x = needString.isEmpty(); //I did this because of the 120 characters limitation
                boolean y = peopleString.isEmpty();
                boolean z = marketString.isEmpty();

                if (problem.isEmpty() & target.isEmpty() & comp.isEmpty() & x & y & z) {
                    signalAlert("Error: All fields Empty ", Alert.AlertType.ERROR);
                    return;
                }
                if (problem.isEmpty() || target.isEmpty() || comp.isEmpty()) {
                    signalAlert("Error: Missing text.", Alert.AlertType.ERROR);
                    return;
                }
                if (need < 1 || need > 10) {
                    signalAlert("Error: Enter a number between 1 and 10 for customer needs", Alert.AlertType.ERROR);
                    return;

                }

                StartUpIdea newIdea = new StartUpIdea(problem, target, need, people, martket, comp);
                signalAlert("Success: Idea added successfully!");
                ideaList.add(newIdea);
                //I wasn't sure if this part was required from the pdf, but added it incase (also reduces work).
                clear(List.of(problemField, targetField, needField, peopleField, marketField, competitorsField));

            } catch (NumberFormatException f) {
                signalAlert("Error: Please enter number for required numerical fields.", Alert.AlertType.ERROR);
            }
        });
        root.getChildren().add(add);
        Button save = new Button("Save");
        save.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");
        save.setOnAction(e -> {
            if (ideaList.isEmpty()) {
                signalAlert("Error: No ideas were added");

            } else {
                FileUtil.saveIdeasToFile(ideaList, new File("ideas.txt"));
                signalAlert("Ideas saved successfully!");
            }
        });
        root.getChildren().add(save);

        Button reset = new Button("Reset");
        reset.setOnAction(e -> {
            Alert warning = new Alert(Alert.AlertType.CONFIRMATION);
            warning.setTitle("WARNING!");
            warning.setHeaderText("Reseting will erase data and Delete the file");
            warning.setContentText("Do you wish to proceed?");

            ButtonType apply = new ButtonType("Apply", ButtonBar.ButtonData.APPLY);
            ButtonType cancel = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);
            warning.getButtonTypes().setAll(apply, cancel);
            warning.showAndWait().ifPresent(confirmation -> {
                if (confirmation == apply) {
                    ideaList.clear();

                    clear(List.of(problemField, targetField, needField, peopleField, marketField, competitorsField));
                    File deleteFile = new File("ideas.txt");
                    if (deleteFile.exists()) {
                        deleteFile.delete();
                        signalAlert("File Deleted");

                    } else {
                        signalAlert("Form Cleared");

                    }
                }

                if (confirmation == cancel) {
                    return;
                }

            });

        });
        root.getChildren().add(reset);
        remove(root);

        Button gtid = new Button("Reveal GTID");
        gtid.setOnAction(e -> {
            String num = "903937182";
            signalAlert("GTID: " + num);
        });
        root.getChildren().add(gtid);
        // not sure if itwas askign us to directly have the button's label as gtid or function that reveals it
        Scene scene = new Scene(root, 400, 300);
        stage.setScene(scene);
        stage.show();
    }

    private void clear(List<TextField> fields) {
        for (TextField field : fields) {
            field.clear();
        }
    }

    private void signalAlert(String message, Alert.AlertType type) {

        Alert alert = new Alert(type);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void signalAlert(String message) {
        signalAlert(message, Alert.AlertType.INFORMATION);
    }

    /**
     * main method to launch the application.
     *
     * @param args command line arguments
     */

    public static void main(String[] args) {
        launch(args);
    }

    private void remove(VBox root) {
        Label removeLabel = new Label("Enter Idea Number to Remove:");
        TextField removeField = new TextField();
        Button removeButton = new Button("Remove Idea");

        removeButton.setOnAction(e -> handleRemoveIdea(removeField));

        root.getChildren().addAll(removeLabel, removeField, removeButton);
    }

    private void handleRemoveIdea(TextField removeField) {
        try {
            int index = Integer.parseInt(removeField.getText()) - 1;
            if (index < 0 || index >= ideaList.size()) {
                signalAlert("Error: Invalid Idea Number.", Alert.AlertType.ERROR);
                return;
            }
            StartUpIdea removedIdea = ideaList.remove(index);
            signalAlert("Success: Removed Idea: " + removedIdea.toString());
            removeField.clear();
        } catch (NumberFormatException ex) {
            signalAlert("Error: Please enter a valid number.", Alert.AlertType.ERROR);
        }
    }

    private void image(VBox root) {

        String url = "https://cdn.pixabay.com/photo/2017/01/31/13/14/brain-2028555_960_720.png";

        Image image = new Image(url);


        ImageView imageView = new ImageView(image);


        imageView.setFitWidth(400);
        imageView.setPreserveRatio(true);
        root.getChildren().add(imageView);


    }




}
