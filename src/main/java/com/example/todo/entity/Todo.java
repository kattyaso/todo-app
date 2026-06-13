package com.example.todo.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Todoアイテムを表すエンティティクラス。
 * @Entity をつけることでJPAがデータベースのテーブルと紐付けてくれます。
 */
@Entity
@Table(name = "todos")
public class Todo {

    /** 主キー。@GeneratedValue で自動採番される */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Todoのタイトル（必須項目） */
    @Column(nullable = false)
    private String title;

    /** 完了フラグ。デフォルトは false（未完了） */
    @Column(nullable = false)
    private boolean completed = false;

    /** レコード作成日時。INSERT 時に自動セットする */
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /** レコード更新日時。UPDATE 時に自動セットする */
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    /** INSERT 前に createdAt と updatedAt を現在時刻でセット */
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    /** UPDATE 前に updatedAt を現在時刻でセット */
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // ─── ゲッター / セッター ───────────────────────────────

    public Long getId() { return id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
}
