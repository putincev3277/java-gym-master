package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private final Map<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> timetable =
            new HashMap<>();

    public void addNewTrainingSession(TrainingSession trainingSession) {


        DayOfWeek day = trainingSession.getDayOfWeek();
        TimeOfDay time = trainingSession.getTimeOfDay();

        // Получаем расписание для дня или создаём новое, если его нет
        TreeMap<TimeOfDay, List<TrainingSession>> daySchedule = timetable.get(day);
        if (daySchedule == null) {
            daySchedule = new TreeMap<>();
            timetable.put(day, daySchedule);
        }

        // Получаем список тренировок на это время или создаём новый, если его нет
        List<TrainingSession> sessionsAtTime = daySchedule.get(time);
        if (sessionsAtTime == null) {
            sessionsAtTime = new ArrayList<>();
            daySchedule.put(time, sessionsAtTime);
        }

        // Добавляем тренировку в список
        sessionsAtTime.add(trainingSession);
    }

    public List<TrainingSession> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        TreeMap<TimeOfDay, List<TrainingSession>> daySchedule = timetable.get(dayOfWeek);
        if (daySchedule == null) return Collections.emptyList();

        List<TrainingSession> result = new ArrayList<>();
        // проходим по всем спискам тренировок и объединяем их
        for (List<TrainingSession> sessions : daySchedule.values()) {
            result.addAll(sessions);
        }
        return result;
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(
            DayOfWeek dayOfWeek,
            TimeOfDay timeOfDay) {

        TreeMap<TimeOfDay, List<TrainingSession>> daySchedule = timetable.get(dayOfWeek);

        if (daySchedule == null) {
            // возвращаем пустой список вместо null
            return Collections.emptyList();
        }

        List<TrainingSession> sessions = daySchedule.get(timeOfDay);
        // возвращаем список или пустой список
        return sessions != null ? sessions : Collections.emptyList();
    }

    public List<CounterOfTrainings> getCountByCoaches() {
        // создаём хеш‑таблицу для подсчёта тренировок по тренерам
        Map<Coach, CounterOfTrainings> coachCounters = new HashMap<>();

        // перебираем все тренировки в расписании
        for (TreeMap<TimeOfDay, List<TrainingSession>> daySchedule : timetable.values()) {
            for (List<TrainingSession> sessionsAtTime : daySchedule.values()) {
                for (TrainingSession session : sessionsAtTime) {
                    Coach coach = session.getCoach();

                    // Получаем счётчик для тренера или создаём новый
                    CounterOfTrainings counter = coachCounters.get(coach);
                    if (counter == null) {
                        counter = new CounterOfTrainings(coach, 1);
                        coachCounters.put(coach, counter);
                    } else {
                        // Увеличиваем счётчик, если тренер уже есть
                        counter.increment();
                    }
                }
            }
        }

        // преобразуем в список и сортируем по убыванию количества тренировок
        List<CounterOfTrainings> result = new ArrayList<>(coachCounters.values());
        result.sort((c1, c2) -> Integer.compare(c2.getCount(), c1.getCount()));

        return result;
    }
}
