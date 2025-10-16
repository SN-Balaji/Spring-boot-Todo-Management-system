package dev.project.spring_boot.Service;

import dev.project.spring_boot.Repository.TodoRepository;
import dev.project.spring_boot.models.Todo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {
    @Autowired
    private TodoRepository tr;

    @PersistenceContext
    private EntityManager em;

    public Todo create(Todo todo){
        return tr.save(todo);
    }

    public Todo getTodo(long id){
        return tr.findById(id).orElseThrow(()->new RuntimeException("Not found"));
    }

    public List<Todo> getAllTodos(){
        return tr.findAll();
    }

    public Todo updateTodo(Todo todo){
        return tr.save(todo);
    }

    public void deleteByID(long id){
        tr.delete(getTodo(id));
    }

    public void deleteByTodo(Todo todo){
        tr.delete(todo);
    }

    public Page<Todo> getTodoByPage(int page, int size){
        Pageable pageable=PageRequest.of(page,size);
        return tr.findAll(pageable);
    }

    public List<Todo> searchByStatus(boolean isCompleted){
        return tr.findByisCompleted(isCompleted);
    }

    @Transactional
    public void deleteAll(){
        em.createNativeQuery("DELETE FROM todo").executeUpdate();
        em.createNativeQuery("ALTER SEQUENCE todo_seq RESTART WITH 1").executeUpdate();
        em.flush();
        em.clear();
    }
}
