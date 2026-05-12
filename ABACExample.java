// Experiment 9: Attribute-Based Access Control (ABAC)
import java.time.LocalTime;

public class ABACExample {
    // User class
    static class User {
        String name;
        String role;
        String department;
        User(String name, String role, String department) {
            this.name = name;
            this.role = role;
            this.department = department;
        }
    }
    // Resource class
    static class Resource {
        String recordType;
        Resource(String recordType) {
            this.recordType = recordType;
        }
    }
    // Environment class
    static class Environment {
        LocalTime accessTime;
        Environment(LocalTime accessTime) {
            this.accessTime = accessTime;
        }
    }
    // ABAC Policy Check
    static boolean checkAccess(User user, Resource resource, Environment env) {
        LocalTime start = LocalTime.of(9, 0);
        LocalTime end = LocalTime.of(17, 0);
        // Time-based rule
        if (env.accessTime.isBefore(start) || env.accessTime.isAfter(end)) {
            return false;
        }
        // Role and Department rule
        if ((user.role.equals("Doctor") || user.role.equals("Nurse")) && user.department.equals("Cardiology")) {
            return true;
        }
        return false;
    }
    static void testAccess(User user, Resource resource, Environment env) {
        if (checkAccess(user, resource, env)) {
            System.out.println(user.name + " -> ACCESS GRANTED");
        } else {
            System.out.println(user.name + " -> ACCESS DENIED");
        }
    }
    public static void main(String[] args) {
        User doctor = new User("Dr. Alice", "Doctor", "Cardiology");
        User nurse = new User("Nina", "Nurse", "Cardiology");
        User outsider = new User("Bob", "Doctor", "Orthopedics");
        Resource record = new Resource("Heart Patient Record");
        Environment env = new Environment(LocalTime.of(10, 30));
        testAccess(doctor, record, env);
        testAccess(nurse, record, env);
        testAccess(outsider, record, env);
    }
}
