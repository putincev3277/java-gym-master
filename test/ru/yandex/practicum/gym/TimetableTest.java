package ru.yandex.practicum.gym;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.*;


public class TimetableTest {

    @Test
    void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        // Проверяем, что за понедельник вернулось одно занятие
        List<TrainingSession> mondaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        Assertions.assertEquals(1, mondaySessions.size());
        Assertions.assertEquals(singleTrainingSession, mondaySessions.get(0));

        // Проверяем, что за вторник не вернулось занятий
        List<TrainingSession> tuesdaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);
        Assertions.assertTrue(tuesdaySessions.isEmpty());

    }

    @Test
    void testGetTrainingSessionsForDayMultipleSessions() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));

        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession mondayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        TrainingSession saturdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.SATURDAY, new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(saturdayChildTrainingSession);

        // Проверить, что за понедельник вернулось одно занятие
        List<TrainingSession> mondaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        Assertions.assertEquals(1, mondaySessions.size());
        Assertions.assertEquals(mondayChildTrainingSession, mondaySessions.get(0));

        // Проверить, что за четверг вернулось два занятия в правильном порядке: сначала в 13:00, потом в 20:00
        List<TrainingSession> thursdaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY);
        Assertions.assertEquals(2, thursdaySessions.size());
        Assertions.assertEquals(thursdayChildTrainingSession, thursdaySessions.get(0)); // 13:00
        Assertions.assertEquals(thursdayAdultTrainingSession, thursdaySessions.get(1)); // 20:00

        // Проверить, что за вторник не вернулось занятий
        List<TrainingSession> tuesdaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);
        Assertions.assertTrue(tuesdaySessions.isEmpty());
    }

    @Test
    void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        //Проверить, что за понедельник в 13:00 вернулось одно занятие

        List<TrainingSession> foundSessions = timetable.getTrainingSessionsForDayAndTime(
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        // проверяем не null, а наличие списка и его размер
        Assertions.assertNotNull(foundSessions);
        Assertions.assertEquals(1, foundSessions.size());
        Assertions.assertEquals(singleTrainingSession, foundSessions.get(0));

        //проверка для несуществующего времени — теперь ожидаем пустой список, а не null
        List<TrainingSession> notFoundSessions = timetable.getTrainingSessionsForDayAndTime(
                DayOfWeek.MONDAY, new TimeOfDay(14, 0));
        Assertions.assertNotNull(notFoundSessions);
        Assertions.assertTrue(notFoundSessions.isEmpty());

    }

    @Test
    void testEmptyTimetable() {
        Timetable timetable = new Timetable();

        for (DayOfWeek day : DayOfWeek.values()) {
            List<TrainingSession> sessions = timetable.getTrainingSessionsForDay(day);
            Assertions.assertTrue(sessions.isEmpty());
        }


        for (DayOfWeek day : DayOfWeek.values()) {
            List<TrainingSession> session = timetable.getTrainingSessionsForDayAndTime(
                    day, new TimeOfDay(10, 0));

            Assertions.assertNotNull(session);
            Assertions.assertTrue(session.isEmpty());
        }
    }

    @Test
    void testTrainingSessionsOrdering() {
        Timetable timetable = new Timetable();
        Coach coach = new Coach("Иванов", "Иван", "Иванович");
        Group group = new Group("Йога", Age.ADULT, 60);

        // Добавляем тренировки в разном порядке, но они должны отсортироваться по времени
        TrainingSession session3 = new TrainingSession(
                group,
                coach,
                DayOfWeek.WEDNESDAY,
                new TimeOfDay(18, 0)
        );

        TrainingSession session1 = new TrainingSession(
                group,
                coach,
                DayOfWeek.WEDNESDAY,
                new TimeOfDay(9, 0)
        );

        TrainingSession session2 = new TrainingSession(
                group,
                coach,
                DayOfWeek.WEDNESDAY,
                new TimeOfDay(15, 30)
        );

        timetable.addNewTrainingSession(session3);
        timetable.addNewTrainingSession(session1);
        timetable.addNewTrainingSession(session2);

        List<TrainingSession> wednesdaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.WEDNESDAY);

        // Проверяем количество
        Assertions.assertEquals(3, wednesdaySessions.size());

        // Проверяем порядок: 09:00 → 15:30 → 18:00
        Assertions.assertEquals(session1, wednesdaySessions.get(0));
        Assertions.assertEquals(session2, wednesdaySessions.get(1));
        Assertions.assertEquals(session3, wednesdaySessions.get(2));
    }

    @Test
    void testDuplicateTrainingSessions() {
        Timetable timetable = new Timetable();
        Coach coach1 = new Coach("Петров", "Пётр", "Петрович");
        Coach coach2 = new Coach("Сидоров", "Сергей", "Сергеевич");
        Group group = new Group("Силовая", Age.ADULT, 90);

        TrainingSession firstSession = new TrainingSession(
                group,
                coach1,
                DayOfWeek.FRIDAY,
                new TimeOfDay(17, 0)
        );

        TrainingSession secondSession = new TrainingSession(
                group,
                coach2,
                DayOfWeek.FRIDAY,
                new TimeOfDay(17, 0)
        ); // То же время

        timetable.addNewTrainingSession(firstSession);
        timetable.addNewTrainingSession(secondSession); // Перезаписывает первую тренировку


        List<TrainingSession> foundSessions = timetable.getTrainingSessionsForDayAndTime(
                DayOfWeek.FRIDAY, new TimeOfDay(17, 0));


        Assertions.assertNotNull(foundSessions);
        Assertions.assertEquals(2, foundSessions.size(), "Должно быть две тренировки в 17:00");

        // проверяем присутствие обеих тренировок в списке
        boolean containsFirst = foundSessions.contains(firstSession);
        boolean containsSecond = foundSessions.contains(secondSession);
        Assertions.assertTrue(containsFirst, "Первая тренировка должна быть в списке");
        Assertions.assertTrue(containsSecond, "Вторая тренировка должна быть в списке");

        // проверяем данные первой тренировки
        TrainingSession session1 = foundSessions.get(0);
        Assertions.assertEquals(coach1, session1.getCoach());
        Assertions.assertEquals(group, session1.getGroup());
        Assertions.assertEquals(DayOfWeek.FRIDAY, session1.getDayOfWeek());
        Assertions.assertEquals(new TimeOfDay(17, 0), session1.getTimeOfDay());

        // проверяем данные второй тренировки
        TrainingSession session2 = foundSessions.get(1);
        Assertions.assertEquals(coach2, session2.getCoach());
        Assertions.assertEquals(group, session2.getGroup());
        Assertions.assertEquals(DayOfWeek.FRIDAY, session2.getDayOfWeek());
        Assertions.assertEquals(new TimeOfDay(17, 0), session2.getTimeOfDay());

        // проверяем полный список тренировок за пятницу
        List<TrainingSession> allFridaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.FRIDAY);
        Assertions.assertEquals(2, allFridaySessions.size());
        Assertions.assertTrue(allFridaySessions.contains(firstSession));
        Assertions.assertTrue(allFridaySessions.contains(secondSession));
    }

    @Test
    void testGetCountByCoaches_EmptyTimetable() {
        // Arrange
        Timetable timetable = new Timetable();

        // Act
        List<CounterOfTrainings> result = timetable.getCountByCoaches();

        // Assert
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty(), "Для пустого расписания должен возвращаться пустой список");
    }

    @Test
    void testGetCountByCoaches_SingleCoachMultipleSessions() {
        // Arrange
        Timetable timetable = new Timetable();
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        Group group1 = new Group("Акробатика для детей", Age.CHILD, 60);
        Group group2 = new Group("Йога", Age.ADULT, 90);

        // Добавляем 3 тренировки одному тренеру в разные дни и время
        timetable.addNewTrainingSession(new TrainingSession(group1, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group2, coach,
                DayOfWeek.WEDNESDAY, new TimeOfDay(18, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group1, coach,
                DayOfWeek.FRIDAY, new TimeOfDay(15, 30)));

        // Act
        List<CounterOfTrainings> result = timetable.getCountByCoaches();

        // Assert
        Assertions.assertEquals(1, result.size(), "Должен быть один тренер в статистике");

        CounterOfTrainings coachStats = result.get(0);
        Assertions.assertEquals(coach, coachStats.getCoach(), "Тренер должен совпадать");
        Assertions.assertEquals(3, coachStats.getCount(), "У тренера должно быть 3 тренировки");
    }

    @Test
    void testGetCountByCoaches_MultipleCoachesDifferentCounts() {
        // Arrange
        Timetable timetable = new Timetable();

        Coach coach1 = new Coach("Васильев", "Николай", "Сергеевич"); // 3 тренировки
        Coach coach2 = new Coach("Петров", "Пётр", "Петрович");     // 2 тренировки
        Coach coach3 = new Coach("Сидоров", "Сергей", "Сергеевич");  // 1 тренировка

        Group group1 = new Group("Акробатика для детей", Age.CHILD, 60);
        Group group2 = new Group("Йога", Age.ADULT, 90);
        Group group3 = new Group("Силовая", Age.ADULT, 120);

        // Тренер 1 — 3 тренировки
        timetable.addNewTrainingSession(new TrainingSession(group1, coach1,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group2, coach1,
                DayOfWeek.WEDNESDAY, new TimeOfDay(18, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group3, coach1,
                DayOfWeek.FRIDAY, new TimeOfDay(15, 30)));

        // Тренер 2 — 2 тренировки
        timetable.addNewTrainingSession(new TrainingSession(group1, coach2,
                DayOfWeek.TUESDAY, new TimeOfDay(14, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group2, coach2,
                DayOfWeek.THURSDAY, new TimeOfDay(16, 0)));

        // Тренер 3 — 1 тренировка
        timetable.addNewTrainingSession(new TrainingSession(group3, coach3,
                DayOfWeek.SATURDAY, new TimeOfDay(10, 0)));

        // Act
        List<CounterOfTrainings> result = timetable.getCountByCoaches();

        // Assert
        Assertions.assertEquals(3, result.size(), "Должно быть три тренера в статистике");

        // Проверяем порядок: сначала тренер с 3 тренировками, потом с 2, потом с 1
        CounterOfTrainings first = result.get(0);
        CounterOfTrainings second = result.get(1);
        CounterOfTrainings third = result.get(2);

        Assertions.assertEquals(coach1, first.getCoach());
        Assertions.assertEquals(3, first.getCount());

        Assertions.assertEquals(coach2, second.getCoach());
        Assertions.assertEquals(2, second.getCount());

        Assertions.assertEquals(coach3, third.getCoach());
        Assertions.assertEquals(1, third.getCount());
    }

    @Test
    void testAddParticipantWithDifferentAgeCategoryThrowsException() {
        // Arrange
        // Создаём взрослую группу
        Group adultGroup = new Group("Йога для взрослых", Age.ADULT, 90);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession trainingSession = new TrainingSession(
                adultGroup, coach, DayOfWeek.MONDAY, new TimeOfDay(18, 0)
        );

        // Создаём участника детского возраста (15 лет → CHILD)
        Participant childParticipant = new Participant("Анна Иванова", 15);

        // Act & Assert
        // Проверяем, что попытка добавить ребёнка во взрослую группу вызывает исключение
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> trainingSession.addParticipant(childParticipant),
                "Участник детского возраста не должен быть добавлен во взрослую группу"
        );
    }

    @Test
    void testAddAdultParticipantToChildGroupThrowsException() {
        // Arrange
        // Создаём детскую группу
        Group childGroup = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Петров", "Пётр", "Петрович");
        TrainingSession trainingSession = new TrainingSession(
                childGroup, coach, DayOfWeek.WEDNESDAY, new TimeOfDay(16, 0)
        );

        // Создаём взрослого участника (25 лет → ADULT)
        Participant adultParticipant = new Participant("Сергей Сидоров", 25);

        // Act & Assert
        // Проверяем, что попытка добавить взрослого в детскую группу вызывает исключение
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> trainingSession.addParticipant(adultParticipant),
                "Взрослый участник не должен быть добавлен в детскую группу"
        );
    }
}
