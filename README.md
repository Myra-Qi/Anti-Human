# Anti-Human

Anti-Human 是一個以 Java 開發的直譯器專案。

## 專案結構

- `src/antihuman/`：直譯器的 Java 原始碼
- `docs/language-spec.md`：語言規格

## 編譯

```sh
mkdir -p out
javac -d out src/antihuman/*.java
```

## 執行

```sh
java -cp out antihuman.Main
```