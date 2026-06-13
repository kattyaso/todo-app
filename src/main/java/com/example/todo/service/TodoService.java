package com.example.todo.service;

import com.example.todo.entity.Todo;
import com.example.todo.repository.TodoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Todoに関するビジネスロジックをまとめたサービスクラス。
 * コントローラーとリポジトリの中間に位置し、処理の流れを制御します。
 */
@Service
@Transactional  // このクラスのメソッドはデフォルトでDBトランザクション管理される
public class TodoService {

    /** Spring が自動でインジェクション（注入）してくれる */
    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    // ─── 全件取得 ─────────────────────────────────────────

    /** 全Todoを取得する */
    @Transactional(readOnly = true)
    public List<Todo> findAll() {
        return todoRepository.findAll();
    }

    // ─── 1件取得 ─────────────────────────────────────────

    /**
     * 指定IDのTodoを取得する。
     * 見つからない場合は RuntimeException をスローする。
     */
    @Transactional(readOnly = true)
    public Todo findById(Long id) {
        return todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todoが見つかりません。ID=" + id));
    }

    // ─── 作成 ─────────────────────────────────────────────

    /** 新しいTodoを作成して保存する */
    public Todo create(Todo todo) {
        return todoRepository.save(todo);
    }

    // ─── 更新 ─────────────────────────────────────────────

    /** 指定IDのTodoを更新する */
    public Todo update(Long id, Todo updatedTodo) {
        // まず対象レコードを取得（存在しなければ例外）
        Todo existing = findById(id);

        // 受け取った値で上書き
        existing.setTitle(updatedTodo.getTitle());
        existing.setCompleted(updatedTodo.isCompleted());

        // saveを呼ぶとUPDATE文が実行される
        return todoRepository.save(existing);
    }

    // ─── 削除 ─────────────────────────────────────────────

    /** 指定IDのTodoを削除する */
    public void delete(Long id) {
        // 存在確認（なければ例外）
        findById(id);
        todoRepository.deleteById(id);
    }

    // ─── 完了状態での絞り込み ──────────────────────────────

    /** 完了 / 未完了でTodoを絞り込む */
    @Transactional(readOnly = true)
    public List<Todo> findByCompleted(boolean completed) {
        return todoRepository.findByCompleted(completed);
    }
}
