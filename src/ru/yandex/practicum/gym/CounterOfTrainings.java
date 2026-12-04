package ru.yandex.practicum.gym;

import java.util.Objects;

public class CounterOfTrainings implements Comparable<CounterOfTrainings> {
	private final Coach coach;
	private Integer trainingsCount;

	public CounterOfTrainings(Coach coach) {
		this.coach = coach;
		this.trainingsCount = 0;
	}

	public void incTrainingsCount() {
		this.trainingsCount++;
	}

	public Integer getTrainingsCount() {
		return this.trainingsCount;
	}

	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass()) return false;

		CounterOfTrainings that = (CounterOfTrainings) o;
		return Objects.equals(coach, that.coach) && Objects.equals(trainingsCount, that.trainingsCount);
	}

	@Override
	public int hashCode() {
		int result = Objects.hashCode(coach);
		result = 31 * result + Objects.hashCode(trainingsCount);
		return result;
	}

	@Override
	public int compareTo(CounterOfTrainings o) {
		return Integer.compare(trainingsCount, o.trainingsCount);
	}
}
