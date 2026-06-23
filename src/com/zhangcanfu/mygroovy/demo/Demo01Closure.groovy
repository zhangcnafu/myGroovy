package com.zhangcanfu.mygroovy.demo


//1.2. 作为对象的闭包
def listener = { e -> println "Clicked on $e.source" }
assert listener instanceof Closure

Closure callback = { println 'Done!' }

Closure<Boolean> isTextFile = {
    File it -> it.name.endsWith('.txt')
}

//1.3. 调用闭包
def isOdd = { int i -> i%2 != 0 }
assert isOdd(3) == true
assert isOdd.call(2) == false

def isEven = { it%2 == 0 }
assert isEven(3) == false
assert isEven.call(2) == true


//3.2.1. this 的含义
class Enclosing {
    void run() {
        def whatIsThisObject = { getThisObject() }
        assert whatIsThisObject() == this
        def whatIsThis = { this }
        assert whatIsThis() == this

        println("3.2.1. this 的含义:"+ whatIsThisObject())
        println("3.2.1. this 的含义:"+ this)
    }
}
class EnclosedInInnerClass {
    class Inner {
        Closure cl = { this }
    }
    void run() {
        def inner = new Inner()
        assert inner.cl() == inner
    }
}
class NestedClosures {
    void run() {
        def nestedClosures = {
            def cl = { this }
            cl()
        }
        assert nestedClosures() == this
        println("3.2.1. this 的含义:"+nestedClosures())
    }
}
def enclosing = new Enclosing()
enclosing.run()

def nestedClosures = new NestedClosures()
nestedClosures.run();


//3.2.2. 闭包的 Owner
class NestedClosuresOwner {
    void run() {
        def nestedClosures = {
            def cl = { owner }
            cl()
        }
        assert nestedClosures() == nestedClosures
        println("3.2.2. 闭包的 Owner:"+nestedClosures())
    }
}
def nestedClosuresOwner = new NestedClosuresOwner()
nestedClosuresOwner.run();