package org.example;

import org.yaml.snakeyaml.Yaml;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class SnakeYamlPersonLoader implements PersonLoader {

    @Override
    public List<Person> loadPersons() {
        InputStream inputStream = getClass()
                .getClassLoader()
                .getResourceAsStream("person.yaml");

        if (inputStream == null) {
            throw new RuntimeException("Файл person.yaml не найден");
        }

        Yaml yaml = new Yaml();
        List<Map<String, Object>> data = yaml.load(inputStream);

        List<Person> persons = new ArrayList<>();

        for (Map<String, Object> item : data) {
            Person person = new Person();
            person.setFirstName((String) item.get("firstName"));
            person.setLastName((String) item.get("lastName"));

            Map<String, Object> addressMap = (Map<String, Object>) item.get("address");

            Address address = new Address();
            address.setStreet((String) addressMap.get("street"));
            address.setCity((String) addressMap.get("city"));
            address.setZipCode((Integer) addressMap.get("zipCode"));
            address.setCountry((String) addressMap.get("country"));

            person.setAddress(address);
            persons.add(person);
        }

        return persons;
    }
}