package btth;

import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class UserManagement {
    public static Supplier<User> userSupplier = User::new;
    public static Predicate<User> isActive = user -> "ACTIVE".equals(user.getStatus());
    public static Function<User, String> getEmail = User::getEmail;
}
