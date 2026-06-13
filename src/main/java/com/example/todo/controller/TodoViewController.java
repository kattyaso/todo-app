package com.example.todo.controller;

import com.example.todo.entity.Todo;
import com.example.todo.service.TodoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * Thymeleafテンプレートを返すMVCコントローラー。
 * @RestController ではなく @Controller を使う点に注意。
 * 戻り値はテンプレートファイル名（文字列）になる。
 */
@Controller
@RequestMapping("/todos")
public class TodoViewController {

    private final TodoService todoService;

    public TodoViewController(TodoService todoService) {
        this.todoService = todoService;
    }

    // ─── GET /todos ──────────────────────────────────────────
    // Todo一覧ページを表示する

    /**
     * Todo一覧を取得してテンプレートに渡す。
     * Model にデータを入れると、テンプレート側で th:each などで使える。
     */
    @GetMapping
    public String list(Model model) {
        var todos = todoService.findAll();
        // "todos" というキーでリストをテンプレートへ渡す
        model.addAttribute("todos", todos);
        // 完了件数（ThymeleafのSpELはJavaラムダ非対応のためコントローラーで計算）
        long completedCount = todos.stream().filter(t -> t.isCompleted()).count();
        model.addAttribute("completedCount", completedCount);
        // 新規作成フォーム用の空エンティティも渡す
        model.addAttribute("newTodo", new Todo());
        return "todos";  // → src/main/resources/templates/todos.html を表示
    }

    // ─── POST /todos ─────────────────────────────────────────
    // フォームからの新規作成

    /** フォームで送信されたTodoを保存し、一覧ページへリダイレクト */
    @PostMapping
    public String create(@ModelAttribute Todo newTodo) {
        todoService.create(newTodo);
        // PRGパターン（Post-Redirect-Get）で二重送信を防ぐ
        return "redirect:/todos";
    }

    // ─── POST /todos/{id}/complete ───────────────────────────
    // 完了状態のトグル（HTMLフォームはPUT/PATCHを送れないのでPOSTで代用）

    /** チェックボックスで完了/未完了を切り替える */
    @PostMapping("/{id}/complete")
    public String toggleComplete(@PathVariable Long id) {
        Todo todo = todoService.findById(id);
        // 現在の状態を反転する
        todo.setCompleted(!todo.isCompleted());
        todoService.update(id, todo);
        return "redirect:/todos";
    }

    // ─── POST /todos/{id}/delete ─────────────────────────────
    // 削除（HTMLフォームはDELETEを送れないのでPOSTで代用）

    /** 指定IDのTodoを削除して一覧ページへリダイレクト */
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        todoService.delete(id);
        return "redirect:/todos";
    }
}
