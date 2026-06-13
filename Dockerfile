# ─────────────────────────────────────────────
# ステージ1: ビルド
#   Maven + JDK21 でアプリをJARにコンパイルする
# ─────────────────────────────────────────────
FROM maven:3.9.16-eclipse-temurin-21 AS builder

# 作業ディレクトリを設定
WORKDIR /app

# pom.xmlだけ先にコピーして依存関係をキャッシュ（ソース変更時のビルドを高速化）
COPY pom.xml .
RUN mvn dependency:go-offline -q

# ソースコードをコピーしてビルド（テストはスキップ）
COPY src ./src
RUN mvn package -DskipTests -q

# ─────────────────────────────────────────────
# ステージ2: 実行
#   軽量なJREだけを含むイメージでアプリを起動する
# ─────────────────────────────────────────────
FROM eclipse-temurin:21-jre

# 作業ディレクトリを設定
WORKDIR /app

# ビルドステージで生成したJARだけをコピー
COPY --from=builder /app/target/*.jar app.jar

# アプリが使用するポートを宣言
EXPOSE 8080

# アプリ起動コマンド
ENTRYPOINT ["java", "-jar", "app.jar"]
