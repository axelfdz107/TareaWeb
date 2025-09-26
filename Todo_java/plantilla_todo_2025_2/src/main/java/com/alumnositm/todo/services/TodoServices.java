package com.alumnositm.todo.services;

import java.util.List;

import com.alumnositm.todo.dtos.request.CreateTodoRequest;
import com.alumnositm.todo.entities.TodoEntity;

public interface TodoServices {

    List   <TodoEntity> allTodos();

    TodoEntity createTodo(CreateTodoRequest createTodoRequest);

    TodoEntity findById(int idTodo);

    TodoEntity updateTodoById(int idTodo, CreateTodoRequest entity);

}

public boolean deleteTodoById(int idTodo) {
    TodoEntity idTodo = findById(idTodo);
    if (idTodo == null) {
        return false;
    }
    todoRepository.delete(idTodo);
    return true;
}
