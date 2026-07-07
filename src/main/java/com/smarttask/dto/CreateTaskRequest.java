package com.smarttask.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class CreateTaskRequest {

    private String name;
    private String description;
    private String priority;
    private LocalDate deadline;
    private Long projectId;
}