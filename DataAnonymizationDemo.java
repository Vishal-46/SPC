// Experiment 5: Data Anonymization Techniques (Masking, k-Anonymity)
import java.util.*;

class Record {
    int id;
    String name;
    int age;
    String gender;
    String zip;
    String disease;
    Record(int id, String name, int age, String gender, String zip, String disease) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.zip = zip;
        this.disease = disease;
    }
}

public class DataAnonymizationDemo {
    public static void main(String[] args) {
        List<Record> dataset = Arrays.asList(
            new Record(1, "Alice", 28, "F", "560001", "Flu"),
            new Record(2, "Bob", 29, "M", "560002", "Diabetes"),
            new Record(3, "Carol", 27, "F", "560001", "Flu"),
            new Record(4, "David", 28, "M", "560002", "Cancer")
        );
        System.out.println("ORIGINAL DATASET");
        printDataset(dataset);
        System.out.println("\nAFTER DATA MASKING");
        applyMasking(dataset);
        System.out.println("\nAFTER k-ANONYMITY (k = 2)");
        applyKAnonymity(dataset);
    }
    // Print dataset
    static void printDataset(List<Record> data) {
        System.out.println("ID\tName\tAge\tGender\tZIP\tDisease");
        for (Record r : data) {
            System.out.println(r.id + "\t" + r.name + "\t" + r.age + "\t" + r.gender + "\t" + r.zip + "\t" + r.disease);
        }
    }
    // Data Masking
    static void applyMasking(List<Record> data) {
        System.out.println("ID\tName\tAge\tGender\tZIP\tDisease");
        for (Record r : data) {
            String maskedName = r.name.charAt(0) + "****";
            String maskedZip = r.zip.substring(0, 3) + "***";
            System.out.println(r.id + "\t" + maskedName + "\t" + r.age + "\t" + r.gender + "\t" + maskedZip + "\t" + r.disease);
        }
    }
    // k-Anonymity (k = 2)
    static void applyKAnonymity(List<Record> data) {
        System.out.println("Age\tGender\tZIP\tDisease");
        for (Record r : data) {
            String ageGroup = (r.age / 10) * 10 + "-" + ((r.age / 10) * 10 + 9);
            String zipGroup = r.zip.substring(0, 3) + "***";
            System.out.println(ageGroup + "\t" + r.gender + "\t" + zipGroup + "\t" + r.disease);
        }
    }
}
