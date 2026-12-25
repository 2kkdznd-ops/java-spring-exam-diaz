# Spring テスト

## 事前準備

1. 接続情報を用意します。
   1. 環境変数を設定するファイルを準備します。

      ```sh
      cp env.example .env
      ```

   2. 環境変数の値を設定します。

2. データベースを用意します。

   ```sh
   psql -U ユーザ名 -h ホスト -c 'CREATE DATABASE "データベース名";' postgres
   ```

3. Spring Boot Application を起動します。

4. 作成したデータベースに接続し、準備ができているか確認してください。
