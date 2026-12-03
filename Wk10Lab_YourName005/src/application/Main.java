package application;

import java.sql.SQLException;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

     //labels
        Label title = new Label("Add User");
        Label personalInfo = new Label("=========Personal Information=========");
        
        Label fullNameLabel = new Label("Full Name");
        Label currentAddress = new Label("Current Address");
        Label number = new Label("Cuntact Number");
        Label email = new Label("Email Address");
        Label education = new Label("Highest Educational Attainment");
        Label gender = new Label("Gender");
        
        Label employement = new Label("=========Employment_Eligibility=========");
        
        Label date = new Label("Date Available");
        Label position = new Label("Desired Position");
        Label salary = new Label("Desired Salary");
        
        Label q1 = new Label("Are you legally authorized to work in the country?");
        Label q2 = new Label("Do you have relatives working for our company?");
        
        Label comment = new Label("if yes, please explain further");
        Label p1 = new Label("By submitting this application, you agree to adher to company policies and provide accurate info throughout the employment process.");
        Label sign = new Label("Applicant's Signature");

        

      //textfields to enter info
        TextField fullname_field = new TextField();
        TextField address_field = new TextField();
        TextField number_field = new TextField();
        TextField email_field = new TextField();
        TextField education_field = new TextField();
        TextField position_field = new TextField();
        TextField salary_field = new TextField();
        TextField comment_field = new TextField();
        TextField sign_field = new TextField();
        
        // radio buttons
        RadioButton male = new RadioButton("Male");
        RadioButton female = new RadioButton("Female");
        RadioButton other = new RadioButton("Other");
        ToggleGroup genderGroup = new ToggleGroup();
        male.setToggleGroup(genderGroup);
        female.setToggleGroup(genderGroup);
        other.setToggleGroup(genderGroup);
        HBox genderBox = new HBox(10, male, female, other);
        
        //for date
        DatePicker datePicker = new DatePicker();
        
        //radio buttons
        RadioButton yes1 = new RadioButton("Yes");
        RadioButton no1 = new RadioButton("No");
        ToggleGroup eligibilityGroup = new ToggleGroup();
        yes1.setToggleGroup(eligibilityGroup);
        no1.setToggleGroup(eligibilityGroup);
        HBox eligibilityBox = new HBox(10, yes1, no1);
        
        RadioButton yes2 = new RadioButton("Yes");
        RadioButton no2 = new RadioButton("No");
        ToggleGroup relativesGroup = new ToggleGroup();
        yes2.setToggleGroup(relativesGroup);
        no2.setToggleGroup(relativesGroup);
        HBox relativesBox = new HBox(10, yes2, no2);
        
        
        
        Button saveButton = new Button("Save");

        GridPane grid = new GridPane();
        
        grid.setPadding(new Insets(15));
        grid.setHgap(10);
        grid.setVgap(10);
        
     // GridPane
        grid.add(title, 0, 0);
        grid.add(personalInfo, 0, 1, 2, 1);

        grid.add(fullNameLabel, 0, 2);
        grid.add(fullname_field, 1, 2);

        grid.add(currentAddress, 0, 3);
        grid.add(address_field, 1, 3);

        grid.add(number, 0, 4);
        grid.add(number_field, 1, 4);

        grid.add(email, 0, 5);
        grid.add(email_field, 1, 5);

        grid.add(education, 0, 6);
        grid.add(education_field, 1, 6);

        grid.add(gender, 0, 7);
        grid.add(genderBox, 1, 7);

        grid.add(employement, 0, 8);

        grid.add(date, 0, 9);
        grid.add(datePicker, 1, 9);

        grid.add(position, 0, 10);
        grid.add(position_field, 1, 10);

        grid.add(salary, 0, 11);
        grid.add(salary_field, 1, 11);

        grid.add(q1, 0, 12);
        grid.add(eligibilityBox, 1, 12);

        grid.add(q2, 0, 13);
        grid.add(relativesBox, 1, 13);

        grid.add(comment, 0, 14);
        grid.add(comment_field, 1, 14);

        grid.add(p1, 0, 15, 2, 1);

        grid.add(sign, 0, 16);
        grid.add(sign_field, 1, 16);

        grid.add(saveButton, 1, 17);

      //action for save button
        
        saveButton.setOnAction(e -> {

            //object to get info later
            EmploymentForm employment = new EmploymentForm();

            //get etnered info
            employment.setFullName(fullname_field.getText());
            employment.setAddress(address_field.getText());
            employment.setNumber(number_field.getText());
            employment.setEmail(email_field.getText());
            employment.setEducation(education_field.getText());

            if (genderGroup.getSelectedToggle() != null) {
                RadioButton selectedGender =
                        (RadioButton) genderGroup.getSelectedToggle();

                employment.setGender(selectedGender.getText());
            }

            if (datePicker.getValue() != null) {
                employment.setDate(
                        java.sql.Date.valueOf(datePicker.getValue()));
            }

            employment.setPosition(position_field.getText());
            //parseDouble - returns intialized double value as a string
            employment.setSalary(Double.parseDouble(salary_field.getText()));
            
            
//to handle datatabse operations
            EmploymentFormDao dao = new EmploymentFormDao();

            try {

                //send info stored with employement object to the database
                dao.saveEmploymentForm(employment);
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Save");
                alert.setContentText("Successful!");
                alert.showAndWait();

            } catch (NumberFormatException exception) {

                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Input Error");
                alert.setContentText("Please enter a valid contact number and salary.");
                alert.showAndWait();

            } catch (SQLException exception) {

                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setContentText("Could not save the application.");
                alert.showAndWait();

                exception.printStackTrace();
            }
        });

        //create windo
     //   Scene scene = new Scene(grid, 350, 300);
        ScrollPane scrollPane = new ScrollPane(grid);
        scrollPane.setFitToWidth(true);

        Scene scene = new Scene(scrollPane, 650, 650);
        stage.setTitle("JavaFX Welcome");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
    	//start javafx application
        launch(args);
    }
}