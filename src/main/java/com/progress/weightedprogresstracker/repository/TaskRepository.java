package com.progress.weightedprogresstracker.repository;

import com.progress.weightedprogresstracker.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Integer> {
    List<Task> findByDate(LocalDate date);
    List<Task> findByDateBetween(LocalDate start, LocalDate end);
}
