package bt4;

import java.util.*;
import java.util.function.*;

class User {
    private String username;

    public User() {
        this.username = "guest";
    }

    public User(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}

public class bt4 {
    public static void main(String[] args) {

        List<User> users = Arrays.asList(
                new User("An"),
                new User("Binh"),
                new User("Cuong")
        );

        Function<User, String> getName = User::getUsername;

        Consumer<String> print = System.out::println;

        Supplier<User> createUser = User::new;

        for (User u : users) {
            print.accept(getName.apply(u));
        }

        User newUser = createUser.get();
        print.accept(newUser.getUsername());
    }
}