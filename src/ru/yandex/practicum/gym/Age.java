package ru.yandex.practicum.gym;

public enum Age {
    CHILD, ADULT;

    public static Age fromAge(int age) {

        if (age >= 10 && age <= 17) {
            return CHILD;
        } else if (age >= 18) {
            return ADULT;
        } else {
            throw new IllegalArgumentException("Возраст " + age + " не соответствует ни одной категории");
        }
    }
}
