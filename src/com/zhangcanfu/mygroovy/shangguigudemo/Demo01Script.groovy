package com.zhangcanfu.mygroovy.shangguigudemo





def obj = new Demo01BasicNotice(bookname: "斗罗大陆",description: "尚硅谷是个学习的好地方");
println(obj.getBookname())

def result = obj.sale 100
println(result)
