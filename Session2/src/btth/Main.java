package btth;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Tạo User bằng Supplier
        User user = UserManagement.userSupplier.get();
        user.setUsername("adminuser");
        user.setEmail("admin@example.com");
        user.setRole("ADMIN");
        user.setStatus("ACTIVE");

        // Kiểm tra username hợp lệ
        boolean isValid = IUserAccount.isStandardLength(user.getUsername());
        System.out.println("Username valid: " + isValid);

        // Lấy email và in ra
        String email = UserManagement.getEmail.apply(user);
        System.out.println("Email: " + email);

        // Tạo danh sách User
        List<User> users = new ArrayList<>();
        User user1 = new User();
        user1.setUsername("user1");
        user1.setEmail("user1@example.com");
        user1.setRole("USER");
        user1.setStatus("ACTIVE");
        users.add(user1);

        User user2 = new User();
        user2.setUsername("user2");
        user2.setEmail("user2@example.com");
        user2.setRole("USER");
        user2.setStatus("INACTIVE");
        users.add(user2);

        User user3 = new User();
        user3.setUsername("user3");
        user3.setEmail("user3@example.com");
        user3.setRole("ADMIN");
        user3.setStatus("ACTIVE");
        users.add(user3);

        User user4 = new User();
        user4.setUsername("user4");
        user4.setEmail("user4@example.com");
        user4.setRole("USER");
        user4.setStatus("ACTIVE");
        users.add(user4);

        // In danh sách
        users.forEach(System.out::println);
    }
}
