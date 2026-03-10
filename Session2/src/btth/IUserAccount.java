package btth;

public interface IUserAccount {
    String getRole();

    default boolean checkAccess() {
        return "ADMIN".equals(getRole());
    }

    static boolean isStandardLength(String username) {
        return username.length() > 5;
    }
}
