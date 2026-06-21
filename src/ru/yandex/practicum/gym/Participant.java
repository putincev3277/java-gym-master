package ru.yandex.practicum.gym;

public class Participant {
    private final String name;
    private final int age;
    private final Age category;

    // конструктор с валидацией возраста (10–59 лет)
    public Participant(String name, int age) {
        this.name = name;
        if (age < 10 || age > 59) {
            throw new IllegalArgumentException("Возраст участника должен быть в диапазоне 10–59 лет");
        }
        this.age = age;
        this.category = Age.fromAge(age); // присваиваем категорию на основе возраста
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Age getCategory() {
        return category;
    }
}
