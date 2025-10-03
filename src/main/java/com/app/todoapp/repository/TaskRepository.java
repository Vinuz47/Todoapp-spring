package com.app.todoapp.repository;

import com.app.todoapp.models.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.format.TextStyle;

public interface TaskRepository  extends JpaRepository<Task,Long> {

}
