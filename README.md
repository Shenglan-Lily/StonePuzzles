# Stone Puzzle

一个使用 Java Swing 编写的 15 数字华容道小游戏。

## 功能

- 使用方向键移动拼图
- 自动统计移动步数
- 点击“重新游戏”随机生成一个一定可解的新局面
- 完成拼图后显示胜利提示
- 按 `Z` 可快速还原完整拼图（调试功能）

## 运行环境

- JDK 8 或更高版本

## 编译和运行

在项目根目录执行：

```bash
mkdir -p out
javac -encoding UTF-8 -d out src/main/java/com/neu/stonepuzzle/MainFrame.java
cp -R src/main/resources/* out/
java -cp out com.neu.stonepuzzle.MainFrame
```

也可以使用 IntelliJ IDEA 打开项目，并运行
`src/main/java/com/neu/stonepuzzle/MainFrame.java` 中的 `main` 方法。

## 操作说明

- `↑` `↓` `←` `→`：移动拼图
- “重新游戏”：重置步数并生成新局面
- `Z`：直接还原拼图

## 项目结构

```text
src/main/java/       Java 源代码
src/main/resources/  图片资源
```
