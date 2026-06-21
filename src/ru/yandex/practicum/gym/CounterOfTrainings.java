package ru.yandex.practicum.gym;

public class CounterOfTrainings {
    private final Coach coach;
    private int count;

    public CounterOfTrainings(Coach coach, int count) {
        this.coach = coach;
        this.count = count;
    }

    public Coach getCoach() {
        return coach;
    }

    public int getCount() {
        return count;
    }

    public void increment() {
        count++;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s: %d тренировок",
                coach.getSurname(), coach.getName(), coach.getMiddleName(), count);
    }
}