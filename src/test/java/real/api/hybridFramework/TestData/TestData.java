package real.api.hybridFramework.TestData;

import java.util.UUID;

public class TestData {
    private final String username;
    private final String password;
    private final String email;
    private final String firstName;
    private final String lastName;
    private final String mobileNumber;

    public TestData(){
        String random = UUID.randomUUID().toString().substring(0, 8);
        this.username = "user_" + random;
        this.password = "Password@123";
        this.email = "user_" + random + "@gmail.com";
        this.firstName = "John";
        this.lastName = "Doe";
        this.mobileNumber = "9876543210";
    }
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }
}


