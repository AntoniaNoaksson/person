package se.iths.antonia.person;

import se.iths.antonia.person.dao.PersonDAO;
import se.iths.antonia.person.dao.PersonDAOImpl;
import se.iths.antonia.person.model.Person;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.List;

//Använd get och set metoder istället för toString
public class Main {
    static void main() throws InterruptedException {
        boolean start = true;
        PersonDAO personDao = new PersonDAOImpl();
        while (start) {
            Thread.sleep(1000);
            String menu = IO.readln("1.Lägg till en person \n" + "2.Visa alla personer\n" + "3.Uppdatera befintligt person\n" +
                    "4.Ta bort en person \n" + "5.Avsluta\n"
                    + "Vänligen ange någon av de ovanstående valen: "
            );
            switch (menu) {
                case "1":
                    IO.println("Lägg till en person");
                    try {
                        String firstName = IO.readln("Förnamn: ");
                        String lastName = IO.readln("Efternamn:");
                        LocalDate dob = LocalDate.parse(IO.readln("Födelsedatum (ÅÅÅÅ-MM-DD):"));
                        Double income = Double.parseDouble(IO.readln("Inkomst:"));
                        personDao.savePerson(firstName, lastName, dob, income);
                        IO.println("--------------------------------------------");
                    } catch (DateTimeException e) {
                        IO.println("Detta format (ÅÅÅÅ-MM-DD) förväntas : " + e.getMessage());
                    } catch (NumberFormatException e) {
                        IO.println("Måste vara ett giltigt tal : " + e.getMessage());
                    }
                    break;
                case "2":
                    IO.println("Visa alla personer");
                    try {
                        List<Person> persons = personDao.getAllPersons();
                        for (Person person : persons) {
                            IO.println(person);
                        }
                        IO.println("---------------------------------------------");
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                    break;
                case "3":
                    String updateValue = IO.readln("Vilket värde vill du uppdatera?\n" + "1.Förnamn\n" +
                            "2.Efternamn\n" + "3.Födelsedatum\n" + "4.Inkomst\n" + "Välj något av det ovanstående alternativen: ");
                    Integer personId = Integer.parseInt(IO.readln("Ange id:t för personen du vill uppdatera"));
                    switch (updateValue) {
                        case "1":
                            String newFirstName = IO.readln("Ange det uppdaterade förnamnet :");
                            personDao.updateFirstName(personId, newFirstName);
                            IO.println("----------------------------------------");
                            break;
                        case "2":
                            String newLastName = IO.readln("Ange det uppdaterade efternamnet :");
                            personDao.updateLastName(personId, newLastName);
                            IO.println("-----------------------------------------");
                            break;
                        case "3":
                            LocalDate newDob = LocalDate.parse(IO.readln("Ange det uppdaterade födelsedatumet" +
                                    "enligt detta format (ÅÅÅÅ-MM-DD)"));
                            personDao.updateDob(personId, newDob);
                            IO.println("------------------------------------");
                            break;
                        case "4":
                            Double newIncome = Double.parseDouble(IO.readln("Ange den uppdaterade inkomsten:"));
                            personDao.updateIncome(personId, newIncome);
                            IO.println("--------------------------------");
                            break;
                        default:
                            IO.println("Ingen av värdena ändrades försök igen");
                    }

                    break;
                case "4":
                    try {
                        Integer deletePerson = Integer.parseInt(IO.readln("Ange id:t på personen som ska tas bort:"));
                        int rows = personDao.deletePerson(deletePerson);

                        if (rows > 0) {
                            IO.println("Personen har tagits bort");
                        } else {
                            IO.println("Ingen person togs bort");
                        }
                        IO.println("-----------------------");
                    } catch (NumberFormatException e) {
                        IO.println("Id:t måste vara ett giltigt heltal.");
                    }
                    break;
                case "5":
                    IO.println("Avsluta ");
                    start = false;
                    IO.println("---------------------------");
                    break;
                default:
                    IO.println("Ogiltigt val, försök igen");
                    break;
            }
        }

    }
}
