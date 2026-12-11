package se.iths.antonia.person.model;

import java.time.LocalDate;

public class Person {

    private Integer id;
    private String firstName;
    private String lastName;
    private LocalDate dob;
    private Double income;

    public Person(Integer id, String firstName, String lastName, LocalDate dob, Double income) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dob = dob;
        this.income = income;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public Double getIncome() {
        return income;
    }

    public void setIncome(Double income) {
        this.income = income;
    }

    @Override
    public String toString() {
        return "Person uppgifter:" + "\n" +
                "id:" + id + "\n" +
                "Förnamn:" + firstName + '\n' +
                "Efternamn:" + lastName + '\n' +
                "Födelsedatum:" + dob + '\n' +
                "Inkomst:" + income + '\n' +
                "----------------------";
    }
}
