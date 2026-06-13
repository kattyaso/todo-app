package com.example.todo.repository;

import com.example.todo.entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * TodoエンティティのDBアクセスを担うリポジトリ。
 * JpaRepository を継承するだけで findAll / findById / save / deleteById などが使えます。
 */
@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {

    /**
     * 完了状態（completed）でTodoを絞り込む。
     * メソッド名を Spring Data JPAの命名規則に従って書くと、SQLを自動生成してくれます。
     */
    List<Todo> findByCompleted(boolean completed);
}
