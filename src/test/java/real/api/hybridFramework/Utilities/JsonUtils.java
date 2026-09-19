package real.api.hybridFramework.Utilities;

import real.api.hybridFramework.TestData.TestData;

import java.io.IOException;
import java.io.InputStream;

public class JsonUtils {
    public static String readJson(String fileName)
            throws IOException {

        InputStream inputStream =
                JsonUtils.class
                        .getClassLoader()
                        .getResourceAsStream(fileName);

        return new String(
                inputStream.readAllBytes()
        );
    }

    public static String replaceValue(
            String json,
            String key,
            String value
    ) {

        return json.replace(
                "{{" + key + "}}",
                value
        );
    }

    public static String getRequestBody(
            String fileName,
            TestData data
    ) throws IOException {

        String json =
                readJson(fileName);

        json = replaceValue(
                json,
                "username",
                data.getUsername()
        );

        json = replaceValue(
                json,
                "password",
                data.getPassword()
        );

        json = replaceValue(
                json,
                "email",
                data.getEmail()
        );

        json = replaceValue(
                json,
                "firstName",
                data.getFirstName()
        );

        json = replaceValue(
                json,
                "lastName",
                data.getLastName()
        );

        json = replaceValue(
                json,
                "mobileNumber",
                data.getMobileNumber()
        );

        return json;
    }
}
