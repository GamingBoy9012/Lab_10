package application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EmploymentFormDao {

//method to get info and send to data base
    public int saveEmploymentForm(EmploymentForm employment) throws SQLException {

        Connection connection = null;
        PreparedStatement statement = null;

        try {
            //get   connections form database class
            connection = Database.getDBConnection();
         
            String query = "INSERT INTO employment_form " +
                    "(full_name, address, number, email, education, gender, date, position, salary) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
          //prepared statement
            statement = connection.prepareStatement(query);

            statement.setString(1, employment.getFullName());
            statement.setString(2, employment.getAddress());
            statement.setString(3, employment.getNumber());
            statement.setString(4, employment.getEmail());
            statement.setString(5, employment.getEducation());
            statement.setString(6, employment.getGender());
            statement.setDate(7, employment.getDate());
            statement.setString(8, employment.getPosition());
            statement.setDouble(9, employment.getSalary());

            //run sql command
            statement.executeUpdate();

            //if successfull return 1
            return 1;
        } finally {

            //close statement and connection when when finished
            if (statement != null) {
                statement.close();
            }

            if (connection != null) {
                connection.close();
            }
        }
    }
}