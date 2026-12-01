package com.study.todo.dto;

import lombok.Getter;

@Getter
public class ErrorResponse {
  private final int status; // 상태코드
  private final String message; // 에러메시지

  public ErrorResponse(int status, String message) {
    this.status = status;
    this.message = message;
  }
}
