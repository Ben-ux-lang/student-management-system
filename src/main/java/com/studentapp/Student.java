package com.studentapp;

/**
 * Represents a student record.
 */
public class Student {
    private final int id;
    private String name;
    private String course;
    private String email;

    public Student(int id, String name, String course, String email) {
        this.id = id;
        this.name = name;
        this.course = nameSafe(course);
        this.email = nameSafe(email);
        this.name = nameSafe(name);
    }

    private String nameSafe(String value) {
        return value == null ? "" : value.trim();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public String getEmail() { return email; }

    public void updateDetails(String name, String course, String email) {
        this.name = nameSafe(name);
        this.course = nameSafe(course);
        this.email = nameSafe(email);
    }

    public String toCsv() {
        return id + "," + clean(name) + "," + clean(course) + "," + clean(email);
    }

    private String clean(String value) {
        return value.replace(",", " ");
    }

    public static Student fromCsv(String line) {
        String[] fields = line.split(",", -1);
        if (fields.length != 4) return null;

        try {
            return new Student(
                Integer.parseInt(fields[0]),
                fields[1],
                fields[2],
                fields[3]
            );
        } catch (NumberFormatException exception) {
            return null;
        }
    }

    @Override
    public String toString() {
        return String.format("%-8d %-24s %-20s %s", id, name, course, email);
    }
}
