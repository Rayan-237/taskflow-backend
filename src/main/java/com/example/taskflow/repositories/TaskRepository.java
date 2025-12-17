package com.example.taskflow.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.taskflow.models.Task;

public interface TaskRepository extends JpaRepository<Task, Long>{


}


