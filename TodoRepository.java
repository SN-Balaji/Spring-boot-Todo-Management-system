package dev.project.spring_boot.Repository;

import dev.project.spring_boot.models.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TodoRepository extends JpaRepository<Todo,Long> {

    List<Todo> findByisCompleted(boolean isCompleted);

}
