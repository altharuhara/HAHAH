package org.example;
import java.util.Map;
import java.util.HashMap;
public class Main {

    static void main() {


        Map<String, String> contacts = new HashMap<>();

        addContact(contacts, "Ivan", "345678");
        addContact(contacts, "Faf", "87654");
        addContact(contacts, "gaga", "23456789");

        addContact(contacts, "kjhg", "243579");

        IO.println(findPhone(contacts, "gwrgga"));

        showAll(contacts);

        deleteContact(contacts, "gaga");
        deleteContact(contacts, "kjhg");


        showAll(contacts);

    }


    static void addContact(Map<String, String> contacts, String name, String phone) {

        if (name == null) {
            throw new IllegalArgumentException("Имя контакта не должно быть пустым");
        }
        if (phone == null) {
            throw new IllegalArgumentException("Телефон не должен быть пустым");
        }
        if (contacts == null) {
            throw new IllegalArgumentException("Справочник контактов не должен быть пустым");
        }


        if (contacts.containsKey(name)) {
            System.out.println("Контакт " + name + " уже есть, телефон обновлен.");
        }
        contacts.put(name, phone);
    }


    static String findPhone(Map<String, String> contacts, String name) {
        return contacts.get(name);
    }


    static void deleteContact(Map<String, String> contacts, String name) {
        contacts.remove(name);

    }


    static void showAll(Map<String, String> contacts) {
        for (Map.Entry<String, String> e : contacts.entrySet()) {
            System.out.println(e.getKey() + " " + e.getValue());
        }
    }
}
