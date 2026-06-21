package ru.yandex.practicum.gym;

import java.util.List;
import java.util.ArrayList;

public class TrainingSession {

    //группа
    private final Group group;
    //тренер
    private final Coach coach;
    //день недели
    private final DayOfWeek dayOfWeek;
    //время начала занятия
    private final TimeOfDay timeOfDay;
    //список участников
    private final List<Participant> participants = new ArrayList<>();

    public TrainingSession(Group group, Coach coach, DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        this.group = group;
        this.coach = coach;
        this.dayOfWeek = dayOfWeek;
        this.timeOfDay = timeOfDay;
    }

    // метод с проверкой соответствия возраста типу группы
    public void addParticipant(Participant participant) {
        // ИЗМЕНЕНО: берём категорию напрямую из объекта Participant
        Age participantAgeCategory = participant.getCategory();
        if (participantAgeCategory != group.getAge()) {
            throw new IllegalArgumentException(
                    "Участник возраста " + participant.getAge() +
                            " не может быть добавлен в группу типа " + group.getAge()
            );
        }
        participants.add(participant);
    }

    public List<Participant> getParticipants() {
        return new ArrayList<>(participants);
    }

    public Group getGroup() {
        return group;
    }

    public Coach getCoach() {
        return coach;
    }

    public DayOfWeek getDayOfWeek() {
        return dayOfWeek;
    }

    public TimeOfDay getTimeOfDay() {
        return timeOfDay;
    }
}
