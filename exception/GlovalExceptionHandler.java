package com.study.todo.exception;

import java.util.NoSuchElementException;

import org.springframework.dao.DataAccessException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;

import com.study.todo.dto.ErrorResponse;

// 모든 컨트롤러에서 던져진 예외를 "한 곳"에서 잡아 JSON으로 응답
@RestController
public class GlovalExceptionHandler {
  @ExceptionHandler(NoSuchElementException.class) // orElseThrow() 가 던지는 예외
  public ResponseEntity<ErrorResponse> handleNotFound(NoSuchFieldException e) {
    return ResponseEntity.status(404)
        .body(new ErrorResponse(404, "헤당 할 일을 찾을 수 없습니다."));
  }

  @ExceptionHandler(DataAccessException.class) // JPA의 DB 오류 (SQLException을 감싼 것)
  public ResponseEntity<ErrorResponse> handleDb(DataAccessException e) {
    return ResponseEntity.status(500)
        .body(new ErrorResponse(500, "데이터를 처리하는 중 오류가 발생했습니다."));
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ErrorResponse> handleEtc(Exception e) {
    return ResponseEntity.status(500)
        .body(new ErrorResponse(500, "서버 오류가 발생했습니다. 잠시 후 다시 시도해 주세요."));
  }
}
