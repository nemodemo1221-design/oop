
import kotlin.math.sqrt

open class GeometricObject {

    var color = "white"
    var filled = false

    constructor()

    constructor(color: String, filled: Boolean) {
        this.color = color
        this.filled = filled
    }

    override fun toString(): String {
        return "Color = $color, Filled = $filled"
    }
}

class Triangle : GeometricObject {

    var side1 = 1.0
    var side2 = 1.0
    var side3 = 1.0

    constructor() : super()

    constructor(side1: Double, side2: Double, side3: Double) {
        this.side1 = side1
        this.side2 = side2
        this.side3 = side3
    }

    fun getArea(): Double {
        val s = (side1 + side2 + side3) / 2

        return sqrt(s * (s - side1) * (s - side2) * (s - side3))
    }

    fun getPerimeter(): Double {
        return side1 + side2 + side3
    }

    override fun toString(): String {
        return "Triangle: side1 = $side1, side2 = $side2, side3 = $side3"
    }
}

class Rectangle : GeometricObject {

    var height = 1.0
    var width = 1.0

    constructor() : super()

    constructor(
        width: Double,
        height: Double,
        color: String,
        filled: Boolean
    ) : super(color, filled) {

        this.width = width
        this.height = height
    }

    fun getArea(): Double {
        return width * height
    }

    fun getPerimeter(): Double {
        return 2 * (width + height)
    }

    override fun toString(): String {
        return "Rectangle: height = $height, width = $width"
    }
}

fun main() {

    val triangle = Triangle(3.0, 4.0, 5.0)

    println(triangle)
    println("Area = ${triangle.getArea()}")
    println("Perimeter = ${triangle.getPerimeter()}")

    val rectangle = Rectangle(5.0, 4.0, "Red", true)

    println(rectangle)
    println("Area = ${rectangle.getArea()}")
    println("Perimeter = ${rectangle.getPerimeter()}")
}
