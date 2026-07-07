package com.smarttask.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class CreateProjectRequest {

    private String name;
    private String description;
    private LocalDate deadline;
}