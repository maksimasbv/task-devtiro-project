package com.max.task.mapper;

import com.max.task.domain.CreateTaskRequest;
import com.max.task.domain.dto.CreateTaskRequestDto;
import com.max.task.domain.dto.TaskDto;
import com.max.task.domain.entity.Task;

public interface TaskMapper {

    CreateTaskRequest fromDto(CreateTaskRequestDto dto);

    TaskDto toDto(Task task);
}
