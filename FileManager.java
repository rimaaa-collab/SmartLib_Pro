import java.io.FileWriter;
import java.io.IOException;

public class FileManager {

    public void saveTransaction(
            Transaction transaction) {

        try {

            FileWriter writer =
                    new FileWriter(
                            "transactions.txt",
                            true);

            writer.write(
                    transaction.toString()
                            + "\n");

            writer.close();

        } catch (IOException e) {

            System.out.println(
                    "Error saving transaction.");
        }
    }
}