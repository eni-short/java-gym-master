package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

	private final Map<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> timetable;

    public Timetable() {
        this.timetable = new HashMap<>();
        for (DayOfWeek day : DayOfWeek.values()) {
            timetable.put(day, new TreeMap<>());
        }
    }

    public void addNewTrainingSession(TrainingSession trainingSession) {
		//сохраняем занятие в расписании
		TreeMap<TimeOfDay, List<TrainingSession>> dayTimetable;
		List<TrainingSession> daySessions;
        dayTimetable = timetable.get(trainingSession.getDayOfWeek());
        boolean daySessionsFound = dayTimetable.containsKey(trainingSession.getTimeOfDay());
        if (!daySessionsFound) {
            daySessions = new ArrayList<>(List.of(trainingSession));
            dayTimetable.put(trainingSession.getTimeOfDay(), daySessions);
        } else {
            daySessions = dayTimetable.get(trainingSession.getTimeOfDay());
            boolean sessionFound = false;
            for (TrainingSession session : daySessions) {
                if (session.getDayOfWeek().equals(trainingSession.getDayOfWeek())) {
                    sessionFound = true;
                    break;
                }
            }
            if (!sessionFound) {
                daySessions.add(trainingSession);
            }
        }
	}

	public TreeMap<TimeOfDay, List<TrainingSession>> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
		TreeMap<TimeOfDay, List<TrainingSession>> trainingsForDay = timetable.get(dayOfWeek);
		if (trainingsForDay == null) {
			return new TreeMap<>();
		}
		return trainingsForDay;
	}

	public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
		TreeMap<TimeOfDay, List<TrainingSession>> trainingsForDay = timetable.get(dayOfWeek);
		if (trainingsForDay == null) {
			return Collections.emptyList();
		}
		return trainingsForDay.getOrDefault(timeOfDay, Collections.emptyList());
	}

	public List<CounterOfTrainings> getCountByCoaches() {
		List<CounterOfTrainings> countByCoaches = new ArrayList<>();
		Map<Coach, CounterOfTrainings> countByCoachesMap = new HashMap<>();
		for (DayOfWeek day : DayOfWeek.values()) {
			TreeMap<TimeOfDay, List<TrainingSession>> trainingSessionsForDay  = getTrainingSessionsForDay(day);
			if (trainingSessionsForDay.isEmpty()) {
				continue;
			}
			for (List<TrainingSession> trainingSessions : trainingSessionsForDay.values()) {
				for (TrainingSession trainingSession : trainingSessions) {
					Coach coach = trainingSession.getCoach();
					boolean coachFound = countByCoachesMap.containsKey(coach);
					if (!coachFound) {
						countByCoachesMap.put(coach, new CounterOfTrainings(coach));
					}
					countByCoachesMap.get(coach).incTrainingsCount();
				}
			}
		}
		for (Map.Entry<Coach, CounterOfTrainings> entry : countByCoachesMap.entrySet()) {
			countByCoaches.add(entry.getValue());
		}
		countByCoaches.sort(Collections.reverseOrder());
		return countByCoaches;
	}
}
