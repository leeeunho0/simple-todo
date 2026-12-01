package com.study.todo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.study.todo.dto.TodoResponse;
import com.study.todo.entity.Todo;
import com.study.todo.repository.TodoRepository;

import org.springframework.transaction.annotation.Transactional; // [수정] jakarta.transaction.Transactional → Spring 의 Transactional
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor // final 필드(todoRepository) 생성자 주입
public class TodoService {
  private final TodoRepository todoRepository;

  @Transactional(readOnly = true) // 조회 전용
  public List<TodoResponse> list() {
    List<TodoResponse> result = new ArrayList<>();
    // 엔티티를 하나씩 DTO로 바꿔 담는다(엔티티를 그대로 내리지 않기 위해)
    for (Todo todo : todoRepository.findAllByOrderByIdAsc()) {
      result.add(new TodoResponse(todo));
    }
    return result;
  }

  public TodoResponse add(String content) {
    // trim() : 앞뒤 공백 제거 후 저장
    Todo saved = todoRepository.save(new Todo(content.trim())); // JpaRepository 의 save()
    return new TodoResponse(saved);
  }

  // [추가] 완료 <-> 미완료 전환
  @Transactional
  public TodoResponse toggle(Long id) {
    // findById는 Optional 을 돌려줌 -> orElseThrow() : 값이 없으면 NoSuchElementExcetion
    Todo todo = todoRepository.findById(id).orElseThrow();
    todo.toggle();
    return new TodoResponse(todoRepository.save(todo));
  }

  // [추가] 삭제
  @Transactional
  public void delete(Long id) {
    Todo todo = todoRepository.findById(id).orElseThrow(); // 없는 id 면 여기서 예외
    todoRepository.delete(todo); // JpaRepository 의 delete()
  }

  // [추가] 완료된 항목 모두 삭제하고, 지운 개수를 돌려줌
  @Transactional
  public int clearDone() {
    List<Todo> doneList = todoRepository.findByDone(true);
    for (Todo todo : doneList) {
      todoRepository.delete(todo);
    }
    return doneList.size();
  }
}