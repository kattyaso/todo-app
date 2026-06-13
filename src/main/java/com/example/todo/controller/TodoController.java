package com.example.todo.controller;

import com.example.todo.entity.Todo;
import com.example.todo.service.TodoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * TodoのCRUD操作を提供するRESTコントローラー。
 *
 * エンドポイント一覧:
 *   GET    /api/todos           - 全Todo取得
 *   GET    /api/todos/{id}      - 1件取得
 *   POST   /api/todos           - 新規作成
 *   PUT    /api/todos/{id}      - 更新
 *   DELETE /api/todos/{id}      - 削除
 *   GET    /api/todos?completed=true/false - 完了状態で絞り込み
 */
@RestController
@RequestMapping("/api/todos")
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    // ─── GET /api/todos ──────────────────────────────────────
    // クエリパラメータ ?completed=true/false があれば絞り込み、なければ全件返す

    /**
     * 全Todoを取得する。
     * ?completed=true で完了済み、?completed=false で未完了のみ絞り込み可能。
     */
    @GetMapping
    public ResponseEntity<List<Todo>> getAll(
            @RequestParam(required = false) Boolean completed) {

        List<Todo> todos = (completed != null)
                ? todoService.findByCompleted(completed)
                : todoService.findAll();

        return ResponseEntity.ok(todos);
    }

    // ─── GET /api/todos/{id} ─────────────────────────────────

    /** 指定IDのTodoを1件取得する */
    @GetMapping("/{id}")
    public ResponseEntity<Todo> getById(@PathVariable Long id) {
        Todo todo = todoService.findById(id);
        return ResponseEntity.ok(todo);
    }

    // ─── POST /api/todos ─────────────────────────────────────

    /** 新しいTodoを作成する。HTTPステータスは201 Created を返す */
    @PostMapping
    public ResponseEntity<Todo> create(@RequestBody Todo todo) {
        Todo created = todoService.create(todo);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // ─── PUT /api/todos/{id} ─────────────────────────────────

    /** 指定IDのTodoを更新する */
    @PutMapping("/{id}")
    public ResponseEntity<Todo> update(
            @PathVariable Long id,
            @RequestBody Todo todo) {

        Todo updated = todoService.update(id, todo);
        return ResponseEntity.ok(updated);
    }

    // ─── DELETE /api/todos/{id} ──────────────────────────────

    /** 指定IDのTodoを削除する。成功時は204 No Content を返す */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        todoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
