package org.example;
import java.util.*;
import java.util.Scanner;
public class Main {

    static void main() {


        Map<String, String> contacts = new HashMap<>();

        addContact(contacts, "Ivan", "345678");
        addContact(contacts, "Faf", "87654");
        addContact(contacts, "gaga", "23456789");

        addContact(contacts, "kjhg", "243579");

        findPhone(contacts, "gaga");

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


    static void findPhone(Map<String, String> contacts, String name) {
        String phone = contacts.get(name);
        if (phone != null) {
            System.out.println(name + " " + phone);
        } else {
            System.out.println("Контакт не найден.");
        }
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
