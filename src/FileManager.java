import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class FileManager {

    private static final String FILE_NAME = "bankData.dat";

    // Save Bank Object
    public static void saveBank(Bank bank) {

        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             new FileOutputStream(FILE_NAME))) {

            output.writeObject(bank);

            System.out.println("\nData saved successfully.");

        } catch (IOException e) {

            System.out.println("\nError while saving data.");
        }
    }

    // Load Bank Object
    public static Bank loadBank() {

        try (ObjectInputStream input =
                     new ObjectInputStream(
                             new FileInputStream(FILE_NAME))) {

            return (Bank) input.readObject();

        } catch (IOException | ClassNotFoundException e) {

            // File not found or first execution
            return new Bank();
        }
    }

}