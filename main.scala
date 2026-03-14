// Scala 3 扩展方法示例
@main
def main(): Unit =
  // 使用扩展方法
  val name = "Hello"
  println(s"${name} 重复3次: ${name.repeat(3)}")
  println(s"${name} 首字母大写: ${name.capitalize}")

  // 为 Int 扩展方法
  println(s"5 的平方: ${5.square}")
  println(s"10 是偶数吗? ${10.isEven}")

  // 为自定义类扩展方法
  val person = Person("alice", 30)
  println(s"人员全大写: ${person.upperName}")
  println(s"人员简介: ${person.intro}")

  // 链式调用
  val text = "  hello world  "
  println(s"清理后: '${text.trim.capitalize}'")

// ==================== 扩展方法定义 ====================

// 为 String 扩展方法
extension (s: String)
  def repeat(n: Int): String = s * n
  def capitalize: String = s.charAt(0).toUpper + s.substring(1)

// 为 Int 扩展方法
extension (n: Int)
  def square: Int = n * n
  def isEven: Boolean = n % 2 == 0

// 为自定义类扩展方法
extension (p: Person)
  def upperName: String = p.name.toUpperCase
  def intro: String = s"${p.name}, ${p.age}岁"

// ==================== 类定义 ====================
class Person(val name: String, val age: Int)
