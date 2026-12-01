package com.study.todo.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@NoArgsConstructor // JPA는 기본생성자가 필요
public class Todo {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY) // AUTO_INCREMENT
  private Long id;

  @Column(nullable = false, length = 100)
  private String content; // 할 일 내용

  private boolean done; // 완료 여부 (처음엔 false)

  private LocalDateTime createAt; // DB에 저장된 시각

  public Todo(String content) {
    this.content = content;
  }

  // 완료 <-> 미완료 뒤집기 (true 면 false 로, false 면 true 로)
  public void toggle() {
    this.done = !this.done;
  }

  @PrePersist // INSERT 직전 자동 실행
  void onCreate() {
    this.createAt = LocalDateTime.now();
  }
}
