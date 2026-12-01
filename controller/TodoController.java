package com.study.todo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.study.todo.dto.ErrorResponse;
import com.study.todo.dto.TodoRequest;
import com.study.todo.dto.TodoResponse;
import com.study.todo.service.TodoService;

import lombok.RequiredArgsConstructor;

// 화면 (Thymeleaf) 과 API가 같은 주소(Localhost:8080)에서 나가므로 @CrossOrigin 은 필요없음
@RestController
@RequiredArgsConstructor
public class TodoController {
  private final TodoService todoService;

  @GetMapping("/api/todos")
  public ResponseEntity<List<TodoResponse>> list() {
    return ResponseEntity.ok(todoService.list());
  }

  @PostMapping("/api/todos")
  public ResponseEntity<Object> add(@RequestBody TodoRequest data) {
    String content = data.getContent();
    // 빈 글자 / 너무 긴 글자는 저장하지 않고 400 으로 돌려보냄 (컬럼 Length = 100)
    if (content == null || content.trim().isEmpty() || content.trim().length() > 100) {
      return ResponseEntity.status(400)
          .body(new ErrorResponse(400, "할 일은 1~100자로 입력해 주세요."));
    }
    return ResponseEntity.ok(todoService.add(content));
  }

  @PostMapping("/api/todos/{id}/toggle")
  public ResponseEntity<Integer> clearDone() {
    return ResponseEntity.ok(todoService.clearDone());
  }
}
