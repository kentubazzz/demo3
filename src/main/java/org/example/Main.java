package org.example;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PersonLoader loader = new SnakeYamlPersonLoader();
        List<Person> persons = loader.loadPersons();

        int i = 1;
        for (Person person : persons) {
            System.out.println(i + ") " + person.getFirstName() + " " + person.getLastName());
            System.out.println(person.getAddress());
            System.out.println();
            i++;
        }

        System.out.println("Нажмите Enter для выхода...");
        new Scanner(System.in).nextLine();
    }
}