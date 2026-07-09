package com.max.task.service;

import com.max.task.domain.CreateTaskRequest;
import com.max.task.domain.entity.Task;

import java.util.List;

public interface TaskService {

    Task createTask(CreateTaskRequest request);

    List<Task> listTasks();
}
