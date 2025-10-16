package dev.project.spring_boot.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;



@Entity
@Data
public class Todo {
    @Id
    @GeneratedValue
    @SequenceGenerator(name = "todo_seq", sequenceName = "todo_id_seq", allocationSize = 1)
    Long ID;
    @NotBlank
    @NotNull
    String activity;
    @Size(min=5,max=15)
    String description;
    boolean isCompleted;
}
