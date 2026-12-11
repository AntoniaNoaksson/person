package se.iths.antonia.person.dao;

import se.iths.antonia.person.model.Person;

import java.time.LocalDate;
import java.util.List;

public interface PersonDAO {
    int savePerson(String firstName, String lastName, LocalDate dob, Double income);

    List<Person> getAllPersons();

    Person findById(Integer id);

    int updateIncome(Integer personId, Double income);

    int updateFirstName(Integer personId, String firstName);

    int updateLastName(Integer personId, String lastName);

    int updateDob(Integer personId, LocalDate dob);

    int deletePerson(Integer personId);
}
