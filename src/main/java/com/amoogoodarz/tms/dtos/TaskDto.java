package com.amoogoodarz.tms.dtos;


import com.amoogoodarz.tms.enums.TaskStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.sql.Timestamp;

@AllArgsConstructor
@Builder

@Data
public class TaskDto {

    private String title;
    private String description;
    private TaskStatus status;
    private String dueDate;
    private Long assigned_user_id;

}
