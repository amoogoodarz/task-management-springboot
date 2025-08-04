package com.amoogoodarz.tms.repositories;

import com.amoogoodarz.tms.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    @Query("SELECT t FROM Task t WHERE t.status = 'TO_DO' ORDER BY t.dueDate ASC")
    List<Task> myTasks();
}
