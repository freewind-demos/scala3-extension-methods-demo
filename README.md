# Scala3 扩展方法示例

## 简介

展示 Scala 3 的扩展方法（Extension Methods），这是 Scala 2 隐式转换的替代方案。

## 基本原理

扩展方法允许在不修改原类的情况下，为现有类型添加新方法。Scala 3 使用 `extension` 关键字定义，比 Scala 2 的隐式转换更清晰、更类型安全。

## 启动和使用

```bash
scala-cli run .
```

## 教程

### 为什么要扩展方法？

当我们需要为现有类添加方法时，有几种选择：
1. 修改原类（不可行，比如 JDK 类）
2. 创建子类继承
3. 使用扩展方法（推荐）

### 定义扩展方法

```scala
extension (s: String)
  def repeat(n: Int): String = s * n
  def capitalize: String = s.charAt(0).toUpper + s.substring(1)
```

### 使用扩展方法

```scala
val name = "hello"
println(name.repeat(3))    // "hellohellohello"
println(name.capitalize)   // "Hello"
```

### 扩展方法的优势

1. **清晰**：明确表示这是扩展的方法
2. **类型安全**：编译器可以进行类型检查
3. **可读性好**：调用时像原生方法一样

### 多参数扩展方法

```scala
extension (s: String)
  def between(prefix: String, suffix: String): String =
    prefix + s + suffix

"world".between("[", "]")  // "[world]"
```

## 关键代码详解

```scala
extension (s: String)
  def repeat(n: Int): String = s * n
```
定义了一个为 String 类型添加 repeat 方法的扩展。

```scala
extension (p: Person)
  def upperName: String = p.name.toUpperCase
```
为自定义类 Person 扩展方法，与扩展 JDK 类方式完全一致。
