import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Set;
import java.util.TreeSet;

public class Main {

    public static void main(String[] args) {

        Set<String> employees = new TreeSet<>();

        try (BufferedReader br =
                     new BufferedReader(new FileReader("src/employes.txt"))) {

            String line;
            while ((line = br.readLine()) != null) {
                employees.add(line);
            }

        } catch (IOException e) {
            System.out.println("Error reading file");
            return;
        }

        for (String employee : employees) {
            System.out.println(employee);
        }
    }
}
