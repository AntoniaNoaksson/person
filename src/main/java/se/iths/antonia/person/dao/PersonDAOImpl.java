package se.iths.antonia.person.dao;

import se.iths.antonia.dbconnection.DatabaseManager;
import se.iths.antonia.person.model.Person;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PersonDAOImpl implements PersonDAO {
    @Override
    public int savePerson(String firstName, String lastName, LocalDate dob, Double income) {
        int rows = 0;

        String sql = """
                INSERT INTO person (first_name, last_name, dob, income)
                VALUES (?, ?, ?, ?)""";


        try (Connection connection = DatabaseManager.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);) {
            preparedStatement.setString(1, firstName);
            preparedStatement.setString(2, lastName);
            preparedStatement.setDate(3, java.sql.Date.valueOf(dob));
            preparedStatement.setDouble(4, income);
            rows = preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rows;
    }

    @Override
    public List<Person> getAllPersons() {
        List<Person> persons = new ArrayList<>();
        String sql = "SELECT * FROM person";

        try (Connection connection =
                     DatabaseManager.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                Person person = createPerson(resultSet);
                persons.add(person);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return persons;
    }


    @Override
    public Person findById(Integer id) {
        String sql = "SELECT * FROM person WHERE person_id = ?";
        try (Connection connection =
                     DatabaseManager.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
        ) {
            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return createPerson(resultSet);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }


    @Override
    public int updateIncome(Integer personId, Double income) {
        int rows = 0;
        String sql = "UPDATE person SET income=?  WHERE person_id= ? ";
        try (Connection connection = DatabaseManager.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);) {
            preparedStatement.setDouble(1, income);
            preparedStatement.setInt(2, personId);
            rows = preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rows;
    }

    @Override
    public int updateFirstName(Integer personId, String firstName) {
        int rows = 0;
        String sql = "UPDATE person SET first_name=?  WHERE person_id= ? ";
        try (Connection connection = DatabaseManager.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);) {
            preparedStatement.setString(1, firstName);
            preparedStatement.setInt(2, personId);
            rows = preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rows;
    }

    @Override
    public int updateLastName(Integer personId, String lastName) {
        int rows = 0;
        String sql = "UPDATE person SET last_name=?  WHERE person_id= ? ";
        try (Connection connection = DatabaseManager.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);) {
            preparedStatement.setString(1, lastName);
            preparedStatement.setInt(2, personId);
            rows = preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rows;
    }

    @Override
    public int updateDob(Integer personId, LocalDate dob) {
        int rows = 0;
        String sql = "UPDATE person SET dob=?  WHERE person_id= ? ";
        try (Connection connection = DatabaseManager.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);) {
            preparedStatement.setDate(1, java.sql.Date.valueOf(dob));
            preparedStatement.setInt(2, personId);
            rows = preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rows;
    }


    @Override
    public int deletePerson(Integer personId) {
        int rows = 0;
        String sql = "DELETE FROM person WHERE person_id = ?";

        try (Connection connection = DatabaseManager.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);) {
            preparedStatement.setInt(1, personId);
            rows = preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rows;
    }

    private Person createPerson(ResultSet resultSet) throws SQLException {
        Integer id = resultSet.getObject("person_id", Integer.class);
        String firstName = resultSet.getString("first_name");
        String lastName = resultSet.getString("last_name");
        LocalDate dob = resultSet.getDate("dob").toLocalDate();
        double income = resultSet.getDouble("income");
        return new Person(id, firstName, lastName, dob, income);
    }
}

