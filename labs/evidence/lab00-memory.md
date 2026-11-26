# Lab0-2 栈与堆内存图实验

## 预测
运行前对下面 3 行代码的预测：
```java
Court d = c1;
d.setName("新羽毛球馆");
System.out.println("c1.getName() = " + c1.getName());
```
学生初始预测：
- 认为执行 `Court d = c1;` 后堆里多出了第二个 `Court` 对象，栈里的 `d` 存着一个不同的新地址；
- 预测 `c1.getName()` 仍然输出 `"羽毛球1号"`。

## 实际现象
运行 `com.courthub.Main` 后，`c1.getName()` 输出 `"新羽毛球馆"`，且 `c1 == d` 为 `true`。

## 证据
执行命令（JDK 21）：
```powershell
javac -encoding UTF-8 -d $env:TEMP\courthub_check D:\claude_workzone\100days\projects\courthub\src\com\courthub\*.java
java -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -cp $env:TEMP\courthub_check com.courthub.Main
```

原始输出：
```text
Court{id=1,name='羽毛球1号', type='BADMINTON', openHour=8, closeHour=22}
Court{id=2,name='篮球场A', type='BASKETBALL', openHour=9, closeHour=21}
Court{id=3,name='足球场A', type='FOOTBALL', openHour=8, closeHour=22}
Court{id=4,name='网球场B', type='TENNIS', openHour=9, closeHour=21}
Court{id=5,name='棒球场2号', type='BASEBALL', openHour=8, closeHour=22}
User{studentId='2024001', name='紫涵'}
User{studentId='2024002', name='荔枝'}
User{studentId='2024003', name='Max'}
c1.getName() = 新羽毛球馆
true
```

## 原因
- 只有 `new` 才会在堆（Heap）里分配新对象。
- `Court d = c1;` 没有 `new`，只是把栈（Stack）上 `c1` 保存的对象内存地址复制了一份给 `d`。
- 因此 `c1` 和 `d` 两个引用变量指向堆里同一个 `Court` 对象；通过 `d.setName("新羽毛球馆")` 修改该对象属性后，通过 `c1.getName()` 读到的也是同一份被修改后的数据。

## 结论（学生复述）
- 栈里有两个变量（`c1` 和 `d`）；
- 堆里只有一个 `Court` 对象，`c1` 和 `d` 是指向同一个对象的两个变量名。
