package dev.project.spring_boot.Controller;

import dev.project.spring_boot.Service.TodoService;
import dev.project.spring_boot.models.Todo;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TodoController {
    @Autowired
    private TodoService ts;

    @GetMapping("/todo")
    String getTodo(){
        return "Todo";
    }

    //Path Variable
    @GetMapping("/{id}")
    @ApiResponses (value={
            @ApiResponse(responseCode = "200",description = "Todo Retrieved"),
            @ApiResponse(responseCode = "404",description = "Todo Not Found")
    })
    ResponseEntity<Todo> Todowithid(@PathVariable long id){
        try{
            Todo get=ts.getTodo(id);
            return new ResponseEntity<>(get,HttpStatus.OK);
        }
        catch(RuntimeException exception){
            return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
        }

    }

    //Request Body
    @PostMapping("/create")
    ResponseEntity<Todo> createUser(@RequestBody Todo todo){
        return new ResponseEntity<>(ts.create(todo), HttpStatus.CREATED) ;
    }

    @GetMapping
    ResponseEntity<List<Todo>> getAllTodos(){
        return new ResponseEntity<>(ts.getAllTodos(),HttpStatus.OK);
    }

    @GetMapping("/page")
    ResponseEntity<Page<Todo>> getTodoByPage(@RequestParam int page, @RequestParam int size){
        return new ResponseEntity<>(ts.getTodoByPage(page,size),HttpStatus.OK);
    }

    @GetMapping("/search")
    ResponseEntity<List<Todo>> SearchByStatus(@RequestParam boolean isCompleted){
        return new ResponseEntity<>(ts.searchByStatus(isCompleted),HttpStatus.OK);
    }

    @PutMapping
    ResponseEntity<Todo> updateTodo(@RequestBody Todo todo){
        return new ResponseEntity<>(ts.updateTodo(todo),HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    void deleteTodoByID(@PathVariable long id){
        ts.deleteByID(id);
    }

    @DeleteMapping("deleteAll")
    void deleteDataBase(){
        ts.deleteAll();
    }

    @DeleteMapping("/delete")
    void deleteTodo(@RequestBody Todo todo){
        ts.deleteByTodo(todo);
    }

}
