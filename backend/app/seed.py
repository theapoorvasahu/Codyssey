from app.database import SessionLocal
from app.models.roadmap_node import RoadmapNode
from app.models.lesson import Lesson


def seed_if_empty():
    db = SessionLocal()
    try:
        if db.query(RoadmapNode).count() >= 1:
            return

        db.add_all([
            RoadmapNode(id=1, quest_id=1, unit="Basics", title="Variables"),
            RoadmapNode(id=2, quest_id=1, unit="Basics", title="Functions"),
            RoadmapNode(id=3, quest_id=1, unit="Control Flow", title="If & When"),
            RoadmapNode(id=4, quest_id=1, unit="Control Flow", title="Loops"),
            RoadmapNode(id=5, quest_id=1, unit="OOP", title="Classes & Objects"),

            Lesson(id=1, roadmap_node_id=1, title="Introduction to Variables", content="""A variable is a named box that holds a value, so you can use it later by name.

In Kotlin you create one with val or var, a name, and a value:

```
val language = "Kotlin"
val year = 2016
```

Kotlin works out the type for you: language is a String, year is an Int. You can also write it yourself:

```
val year: Int = 2016
```

Try it: create a variable for your name and print it with println(name).""", xp_reward=5),
            Lesson(id=2, roadmap_node_id=1, title="val vs var", content="""Kotlin has two kinds of variables.

val is read-only. Once set, it can't change:
```
val pi = 3.14
pi = 3.0   // error: val cannot be reassigned
```

var can change:
```
var score = 0
score = 10
score += 5   // now 15
```

Rule of thumb: use val by default and switch to var only when the value really needs to change. Fewer things changing means fewer bugs.""", xp_reward=5),
            Lesson(id=3, roadmap_node_id=1, title="Variable Practice", content="""Practice time. Work out each answer before you run it.

1. What does this print?
```
var lives = 3
lives = lives - 1
println(lives)
```

2. Why won't this compile?
```
val name = "Ria"
name = "Aman"
```

3. Write two lines: a val for your city and a var for today's steps, then add 500 to the steps.

Answers: 1 prints 2. 2 fails because name is a val. 3: val city = "Jhansi", var steps = 0, then steps += 500.""", xp_reward=10),
            Lesson(id=4, roadmap_node_id=2, title="Creating Functions", content="""A function is a named block of code you can run again and again.

```
fun greet() {
    println("Hello!")
}

greet()   // prints Hello!
greet()   // prints it again
```

fun starts the function, greet is its name, and the code inside { } runs every time you call greet().

Functions keep code short and organised: write it once, use it everywhere.""", xp_reward=10),
            Lesson(id=5, roadmap_node_id=2, title="Function Parameters", content="""Functions can take inputs (parameters) and give back a result (return type).

```
fun add(a: Int, b: Int): Int {
    return a + b
}

val total = add(2, 3)   // 5
```

a and b are parameters, each with a type. The : Int after the brackets says the function returns an Int.

When the body is one expression, Kotlin lets you write it in one line:
```
fun add(a: Int, b: Int) = a + b
```

Try it: write fun square(n: Int) that returns n times n.""", xp_reward=10),
            Lesson(id=6, roadmap_node_id=5, title="Classes", content="""A class is a blueprint that describes a kind of thing: what it has and what it can do.

```
class Dog(val name: String) {
    fun bark() {
        println(name + " says woof")
    }
}
```

name is a property (something a Dog has). bark() is a function inside the class, called a method (something a Dog can do).

The class itself is only the design. Next lesson, you build real dogs from it.""", xp_reward=15),
            Lesson(id=7, roadmap_node_id=5, title="Objects", content="""An object is one real thing built from a class.

```
val bruno = Dog("Bruno")
val coco = Dog("Coco")

bruno.bark()   // Bruno says woof
coco.bark()    // Coco says woof
```

Both come from the same Dog class but hold their own data. Use a dot to reach an object's properties and methods: bruno.name gives "Bruno".

Unlike Java, Kotlin needs no new keyword to create an object.""", xp_reward=15),
            Lesson(id=8, roadmap_node_id=5, title="Constructors", content="""A constructor sets up an object when it's created.

The primary constructor sits right after the class name:
```
class User(val name: String, var age: Int)

val u = User("Ria", 20)
```

Add an init block to run code at creation:
```
class User(val name: String) {
    init {
        println("Created " + name)
    }
}
```

You can also give default values, so callers can skip them:
```
class User(val name: String, val role: String = "Student")
```""", xp_reward=20),
            Lesson(id=9, roadmap_node_id=3, title="if / else", content="""if runs code only when a condition is true, and else handles the other case.

```
val marks = 72
if (marks >= 40) {
    println("Pass")
} else {
    println("Fail")
}
```

In Kotlin, if is an expression, so it can return a value:
```
val result = if (marks >= 40) "Pass" else "Fail"
```

That's why Kotlin has no ternary ? : operator. if already does the job.""", xp_reward=10),
            Lesson(id=10, roadmap_node_id=3, title="when", content="""when picks one branch out of many, like a cleaner switch.

```
val day = 3
val name = when (day) {
    1 -> "Monday"
    2 -> "Tuesday"
    3 -> "Wednesday"
    else -> "Another day"
}
```

Each branch is value -> result. else catches everything not listed.

when can also check ranges and conditions:
```
when (marks) {
    in 90..100 -> println("A")
    in 75..89 -> println("B")
    else -> println("Keep going")
}
```""", xp_reward=10),
            Lesson(id=11, roadmap_node_id=4, title="for loops", content="""A for loop repeats code for each item in a range or a list.

```
for (i in 1..5) {
    println(i)   // 1 2 3 4 5
}
```

1..5 is a range from 1 to 5, both included. Other useful ranges:
```
for (i in 1 until 5)   // 1 to 4
for (i in 10 downTo 1) // counts down
```

Looping over a list:
```
val fruits = listOf("Apple", "Mango", "Banana")
for (fruit in fruits) {
    println(fruit)
}
```""", xp_reward=15),
            Lesson(id=12, roadmap_node_id=4, title="while loops", content="""A while loop repeats as long as its condition stays true.

```
var count = 3
while (count > 0) {
    println(count)
    count--
}
println("Go!")
```

This prints 3, 2, 1, Go!. Each pass lowers count until the condition is false.

Careful: if the condition never becomes false, the loop runs forever. Always change something inside the loop.

Use for when you know how many times to repeat, and while when you don't.""", xp_reward=15),

                        # ---------- Java ----------
                        RoadmapNode(id=6, quest_id=2, unit="Basics", title="Variables & Types"),
                        RoadmapNode(id=7, quest_id=2, unit="Basics", title="Methods"),
                        RoadmapNode(id=8, quest_id=2, unit="Control Flow", title="If & Switch"),

                        Lesson(id=13, roadmap_node_id=6, title="Primitive types", content="""In Java, every variable must say its type, and it can never change type.

```
int age = 20;
double price = 99.5;
boolean isOpen = true;
char grade = 'A';
```

These are primitive types: simple values stored directly. The common ones:
int for whole numbers
double for decimals
boolean for true or false
char for a single character

Every statement ends with a semicolon. Forgetting it is the most common first Java error.""", xp_reward=5),
                        Lesson(id=14, roadmap_node_id=6, title="Strings", content="""A String holds text. In Java it's a class, so it starts with a capital S.

```
String name = "Ria";
String greeting = "Hello, " + name;   // Hello, Ria
```

Useful methods:
```
name.length()        // 3
name.toUpperCase()   // RIA
name.charAt(0)       // 'R'
```

To compare two strings, use equals, not ==:
```
name.equals("Ria")   // true
```

== checks whether they are the same object in memory, which isn't what you usually want.""", xp_reward=5),
                        Lesson(id=15, roadmap_node_id=7, title="Writing a method", content="""A method is Java's name for a function. It states its return type, name and parameters.

```
int add(int a, int b) {
    return a + b;
}

int total = add(2, 3);   // 5
```

If a method returns nothing, its return type is void:
```
void greet(String name) {
    System.out.println("Hello, " + name);
}
```

Every parameter needs a type, and the value you return must match the return type.""", xp_reward=10),
                        Lesson(id=16, roadmap_node_id=7, title="static and main", content="""Every Java program starts running at the main method:

```
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, Java!");
    }
}
```

public means anyone can call it. static means it belongs to the class itself, so Java can run it without creating an object first. void means it returns nothing. String[] args holds anything typed after the program name.

Any other static method can be called straight from main, without an object.""", xp_reward=10),
                        Lesson(id=17, roadmap_node_id=8, title="if / else", content="""if runs code only when a condition is true. else covers the rest, and else if adds more checks.

```
int marks = 72;
if (marks >= 90) {
    System.out.println("A");
} else if (marks >= 40) {
    System.out.println("Pass");
} else {
    System.out.println("Fail");
}
```

Java checks from top to bottom and runs only the first branch that matches.

Comparisons: ==, !=, >, <, >=, <=. Combine them with && (and) and || (or).""", xp_reward=10),
                        Lesson(id=18, roadmap_node_id=8, title="switch", content="""switch chooses between many fixed values.

```
int day = 3;
switch (day) {
    case 1:
        System.out.println("Monday");
        break;
    case 3:
        System.out.println("Wednesday");
        break;
    default:
        System.out.println("Another day");
}
```

break stops the switch. Without it, Java falls through and runs the next case too, which is a classic bug.

Newer Java (14+) has a shorter form with no fall-through:
```
switch (day) {
    case 1 -> System.out.println("Monday");
    default -> System.out.println("Another day");
}
```""", xp_reward=10),
        ])
        db.commit()
    finally:
        db.close()