import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;

class User {
    private String username;
    private String role;

    public User(String username, String role) {
        this.username = username;
        this.role = role;
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }

    public String toString() {
        return "Username: " + username + ", Role: " + role;
    }
}

public class bt1 {
    public static void main(String[] args) {

        User user = new User("tungle", "ADMIN");

        Predicate<User> isAdmin = u -> u.getRole().equals("ADMIN");

        Function<User, String> getUsername = u -> u.getUsername();

        Consumer<User> printUser = u -> System.out.println(u);

        Supplier<User> createUser = () -> new User("guest", "USER");

        System.out.println("Is Admin: " + isAdmin.test(user));

        String username = getUsername.apply(user);
        System.out.println("Username: " + username);

        printUser.accept(user);

        User newUser = createUser.get();
        System.out.println("New User: " + newUser);
    }
}