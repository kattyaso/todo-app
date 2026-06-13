# Todo App — CLAUDE.md

Spring Boot 4.0.6 + Java 21 + H2 + Spring Data JPA で作ったシンプルなTodoアプリ。
初心者向けに日本語コメントを必ず書くこと。

## 技術スタック

| 技術 | バージョン |
|------|-----------|
| Java | 21 |
| Spring Boot | 4.0.6 |
| Spring Data JPA | Boot管理 |
| H2 Database | Boot管理（インメモリ） |
| ビルドツール | Maven |

## プロジェクト構成

```
src/main/java/com/example/todo/
├── TodoApplication.java          # エントリーポイント
├── entity/
│   └── Todo.java                 # JPAエンティティ（todosテーブル）
├── repository/
│   └── TodoRepository.java       # DBアクセス層（Spring Data JPA）
├── service/
│   └── TodoService.java          # ビジネスロジック層
└── controller/
    └── TodoController.java       # REST APIエンドポイント

src/main/resources/
└── application.yaml              # 設定ファイル（H2, JPA, サーバー）
```

## REST APIエンドポイント

| メソッド | パス | 説明 |
|---------|------|------|
| GET | /api/todos | 全件取得 |
| GET | /api/todos?completed=true | 完了済みのみ取得 |
| GET | /api/todos/{id} | 1件取得 |
| POST | /api/todos | 新規作成 |
| PUT | /api/todos/{id} | 更新 |
| DELETE | /api/todos/{id} | 削除 |

## Todoエンティティのフィールド

| フィールド | 型 | 説明 |
|-----------|-----|------|
| id | Long | 主キー（自動採番） |
| title | String | タイトル（必須） |
| completed | boolean | 完了フラグ（デフォルト: false） |
| createdAt | LocalDateTime | 作成日時（自動セット） |
| updatedAt | LocalDateTime | 更新日時（自動セット） |

## ローカル起動

```bash
./mvnw spring-boot:run
```

- アプリ: http://localhost:8080
- H2コンソール: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:tododb`
  - ユーザー名: `sa`
  - パスワード: （空欄）

## curl コマンド例

```bash
# 全件取得
curl http://localhost:8080/api/todos

# 作成
curl -X POST http://localhost:8080/api/todos \
  -H "Content-Type: application/json" \
  -d '{"title":"牛乳を買う"}'

# 更新（完了にする）
curl -X PUT http://localhost:8080/api/todos/1 \
  -H "Content-Type: application/json" \
  -d '{"title":"牛乳を買う","completed":true}'

# 削除
curl -X DELETE http://localhost:8080/api/todos/1
```

## コーディング規約

- **日本語コメント必須**: クラス・メソッドには必ず日本語で説明を書く
- **レイヤー分離**: Controller → Service → Repository の順に依存させる
- **コンストラクタインジェクション**: `@Autowired` より推奨
- **トランザクション**: 参照系は `@Transactional(readOnly = true)` を使う
- Jakartaネームスペース使用（Spring Boot 4.x / Jakarta EE 10）
