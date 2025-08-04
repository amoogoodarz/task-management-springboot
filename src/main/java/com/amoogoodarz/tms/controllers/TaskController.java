package com.amoogoodarz.tms.controllers;


import com.amoogoodarz.tms.dtos.TaskDto;
import com.amoogoodarz.tms.entities.Task;
import com.amoogoodarz.tms.entities.User;
import com.amoogoodarz.tms.enums.TaskStatus;
import com.amoogoodarz.tms.repositories.TaskRepository;
import com.amoogoodarz.tms.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.sql.Timestamp;
import java.util.List;
import java.util.Objects;

@AllArgsConstructor

@Controller
public class TaskController {
    private final UserRepository userRepository;
    private final TaskRepository taskRepository;

    @PostMapping("/add")
    public ResponseEntity<String> addTask(@RequestBody List<TaskDto> newTasks){
        System.out.println("add task");
        boolean AllUsersExist = true;
        for(TaskDto task : newTasks){
            User result = userRepository.findById(task.getAssigned_user_id()).orElse(null);
            System.out.println(result);
            if(result != null) {
                System.out.println(task.getTitle());
                System.out.println(task.getDescription());
                Task newTask = Task.builder()
                        .title(task.getTitle())
                        .description(task.getDescription())
                        .status(TaskStatus.TO_DO)
                        .dueDate(Timestamp.valueOf(task.getDueDate()))
                        .user(result)
                        .build();
                taskRepository.save(newTask);
            }
            else{
                AllUsersExist = false;
            }
        }
        if(AllUsersExist)
            return ResponseEntity.ok("success");
        return ResponseEntity.ok("fail");
    }

    @PutMapping("{taskId}/assign/{userId}")
    public ResponseEntity<String> assignTask(@PathVariable String taskId, @PathVariable String userId){
        User user = userRepository.findById(Long.valueOf(userId)).orElse(null);
        Task task = taskRepository.findById(Long.valueOf(taskId)).orElse(null);
        if(user == null || task == null)
            return ResponseEntity.ok("fail");

        task.setUser(user);
        taskRepository.save(task);

        return ResponseEntity.ok("success");
    }



    @PutMapping("start/{taskId}")
    public ResponseEntity<String> startTask(@PathVariable String taskId){
        Task task = taskRepository.findById(Long.valueOf(taskId)).orElse(null);

        if(task == null || task.getUser() == null)
            return ResponseEntity.ok("fail");

        User user = task.getUser();

        if(!task.getStatus().equals(TaskStatus.TO_DO))
            return ResponseEntity.ok("fail");

        task.setStatus(TaskStatus.IN_PROGRESS);
        taskRepository.save(task);

        user.setScore(user.getScore() + 1);
        userRepository.save(user);

        return ResponseEntity.ok("success");
    }

    @PutMapping("finish/{taskId}")
    public ResponseEntity<String> finishTask(@PathVariable String taskId){
        Task task = taskRepository.findById(Long.valueOf(taskId)).orElse(null);

        if(task == null || task.getUser() == null)
            return ResponseEntity.ok("fail");

        User user = task.getUser();

        if(!task.getStatus().equals(TaskStatus.IN_PROGRESS))
            return ResponseEntity.ok("fail");

        task.setStatus(TaskStatus.DONE);
        taskRepository.save(task);

        user.setScore(user.getScore() + 2);
        userRepository.save(user);

        return ResponseEntity.ok("success");
    }

    @GetMapping("recommend/{userId}")
    public ResponseEntity<TaskDto> recommendTask(@PathVariable String userId){
        List<Task> targetTasks = taskRepository.myTasks();
        List<User> allUsers = userRepository.findAllByOrderByScore();

        double i = 1;

        for(User user : allUsers){
            if(Objects.equals(user.getId(), Long.valueOf(userId)))
                break;
            i++;
        }
        i = i/allUsers.size();

        i = i*targetTasks.size();
        int index = (int) i;

        Task myTask = targetTasks.get(index);

        TaskDto result = TaskDto.builder()
                .title(myTask.getTitle())
                .description(myTask.getDescription())
                .dueDate(String.valueOf(myTask.getDueDate()))
                .status(myTask.getStatus())
                .assigned_user_id(myTask.getUser().getId())
                .build();
        return ResponseEntity.ok(result);

    }


}
