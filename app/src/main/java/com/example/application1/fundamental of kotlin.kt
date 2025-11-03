package com.example.application1

fun main(args: Array<String>) {
    print("hello world")

    // mutable
    // we can reassign values to mutable variables
    var age = 15
    age = 20
    println("\nUpdated age: $age")

    // immutable
    // we can't reassign values to immutable variables
    val roll = 18
    println("Roll number: $roll")

    var a: Boolean = true
    var b: Char = 'R'
    var c: Byte = 12
    var d: Short = -356
    var e: Int = 43543
    var f: Long = -51321354L
    var i: Float = 5.6451344F
    var h: Double = 7.32644564

    println(a)
    println(b)
    println(c)
    println(d)
    println(e)
    println(f)
    println(i)
    println(h)

    var x: Double = 132.32
    var v: Int = x.toInt()
    var z: Byte = v.toByte()

    println(x)
    println(v)
    println(z)

    var str: String = "Hello world"
    var len: Int = str.length
    var isEqual: Boolean = str.equals("Hello world")
    var username: String = "  softwarica"

    println(username.trim())
    println(str)
    println(len)
    println(str.isEmpty())
    println(str.lowercase())
    println(str.uppercase())
    println(isEqual)
    print(str.plus(", How are you?"))
}
