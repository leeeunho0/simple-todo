package com.study.todo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.study.todo.entity.Todo;

public interface TodoRepository extends JpaRepository<Todo, Long> {
  // Query Method : 메서드 이름만 쓰면 쿼리가 자동 생성됨
  // -> SELECT * FROM todo ORDER BY id ASC (오래된 것이 위, 새로 쓴 것이 아래)
  List<Todo> findAllByOrderByIdAsc();

  // [추가] done 컬럼이 true / false 인 것만 조회 -> WHERE done = ?
  List<Todo> findByDone(boolean done);
}
