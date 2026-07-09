package com.max.task.service;

import com.max.task.domain.CreateTaskRequest;
import com.max.task.domain.UpdateTaskRequest;
import com.max.task.domain.entity.Task;

import java.util.List;
import java.util.UUID;

public interface TaskService {

    Task createTask(CreateTaskRequest request);

    List<Task> listTasks();

    Task updateTask(UUID taskId, UpdateTaskRequest request);

    void deleteTask(UUID taskId);
}
