package real.api.hybridFramework.Context;

public class ResponseContext {
    private static String token;
    private static String email;
    private static int userId;

    public static String getToken() {
        return token;
    }

    public static void setToken(String token) {

        real.api.hybridFramework.Context.ResponseContext.token = token;
    }

    public static String getEmail() {
        return email;
    }

    public static void setEmail(String email) {
        real.api.hybridFramework.Context.ResponseContext.email = email;
    }

    public static int getUserId() {
        return userId;
    }

    public static void setUserId(int userId) {
        real.api.hybridFramework.Context.ResponseContext.userId = userId;
    }
}
