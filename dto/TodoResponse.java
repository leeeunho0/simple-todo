package com.study.todo.dto;

import com.study.todo.entity.Todo;

import lombok.Getter;

@Getter // JSON 변환에 getter 필수
public class TodoResponse {
  private final Long id;
  private final String content;
  private final boolean done;

  // 엔티티를 그대로 내리지 않고, 필요한 값만 DTO에 옮겨 담는다
  public TodoResponse(Todo todo) {
    this.id = todo.getId();
    this.content = todo.getContent();
    this.done = todo.isDone();
  }
}
