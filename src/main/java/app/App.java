package app;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class App {

    public String greet(String name) {
        if (name == null) {
            throw new IllegalArgumentException("Имя не должно быть null");
        }

        return "Привет, " + name + "!";
    }

    public static void main(String[] args) throws IOException {
        Properties properties = new Properties();

        try (InputStream input = App.class.getClassLoader()
                .getResourceAsStream("app.properties")) {

            if (input == null) {
                throw new IllegalStateException("Файл app.properties не найден");
            }

            properties.load(input);
        }

        String name = properties.getProperty("student.name");

        App app = new App();
        System.out.println(app.greet(name));
    }
}
