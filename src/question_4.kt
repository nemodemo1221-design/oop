
abstract class Shape(var color: String) {

    abstract fun getArea(): Double

    override fun toString(): String {
        return "Color = $color, Area = ${getArea()}"
    }
}

class Rectangle(
    color: String,
    var length: Int,
    var width: Int
) : Shape(color) {

    override fun getArea(): Double {
        return (length * width).toDouble()
    }

    override fun toString(): String {
        return "Rectangle: Color = $color, Length = $length, Width = $width, Area = ${getArea()}"
    }
}

class Triangle(
    color: String,
    var base: Int,
    var height: Int
) : Shape(color) {

    override fun getArea(): Double {
        return 0.5 * base * height
    }

    override fun toString(): String {
        return "Triangle: Color = $color, Base = $base, Height = $height, Area = ${getArea()}"
    }
}

fun main() {

    val rectangle = Rectangle("Red", 5, 4)

    val triangle = Triangle("Blue", 6, 8)

    println(rectangle)
    println(triangle)

    val shapes: Array<Shape> = arrayOf(rectangle, triangle)

    for (i in shapes) {
        println("Area = ${i.getArea()}")
    }
}
