// Experiment 8: Role-Based Access Control Mechanism (RBAC)
public class RBACExample {
    // Step 1: Define Roles
    enum Role { ADMIN, USER, GUEST }
    // Step 2: Create User class
    static class User {
        String username;
        Role role;
        User(String username, Role role) {
            this.username = username;
            this.role = role;
        }
    }
    // Step 3: Access Control Method
    static void checkAccess(User user, String action) {
        System.out.print(user.username + " (" + user.role + ") -> ");
        switch (user.role) {
            case ADMIN:
                System.out.println("Access GRANTED for " + action);
                break;
            case USER:
                if (action.equalsIgnoreCase("delete")) {
                    System.out.println("Access DENIED for " + action);
                } else {
                    System.out.println("Access GRANTED for " + action);
                }
                break;
            case GUEST:
                if (action.equalsIgnoreCase("view")) {
                    System.out.println("Access GRANTED for " + action);
                } else {
                    System.out.println("Access DENIED for " + action);
                }
                break;
        }
    }
    public static void main(String[] args) {
        // Create users with different roles
        User admin = new User("Alice", Role.ADMIN);
        User user = new User("Bob", Role.USER);
        User guest = new User("Charlie", Role.GUEST);
        System.out.println("------ ROLE BASED ACCESS CONTROL ------");
        // Admin actions
        checkAccess(admin, "upload");
        checkAccess(admin, "download");
        checkAccess(admin, "delete");
        // User actions
        checkAccess(user, "upload");
        checkAccess(user, "download");
        checkAccess(user, "delete");
        // Guest actions
        checkAccess(guest, "view");
        checkAccess(guest, "upload");
    }
}
