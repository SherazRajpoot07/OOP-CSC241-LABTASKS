
import java.io.*;
import java.util.ArrayList;

public class BillFileHandler {

    private static final String FILE_NAME = "lesco.dat";

    // Save ArrayList into binary file
    public static void saveBills(
            ArrayList<LescoBill> bills) throws IOException {

        try (ObjectOutputStream out =
                new ObjectOutputStream(
                    new FileOutputStream(FILE_NAME))) {

            out.writeObject(bills);

        }
    }

    // Read ArrayList from binary file
    @SuppressWarnings("unchecked")
    public static ArrayList<LescoBill> loadBills()
            throws IOException, ClassNotFoundException {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream in =
                new ObjectInputStream(
                    new FileInputStream(file))) {

            return (ArrayList<LescoBill>) in.readObject();
        }
    }
}
