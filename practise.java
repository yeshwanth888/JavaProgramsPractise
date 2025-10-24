public class Main {
    public static void main (String[] args) {
        int age = 20;

        if (age >=18) {
            System.out.println ("You are major");
        }
    }
}


// ifelse

public class Main {
    public static void main (String[] args) {
        if (age >= 18) {
            System.out.println ("you are major");
        } else {
            System.out.println ("You are minor");
        }
    }
}

// if else if else

public class Main {
    public static void main (String [] args) {
        if (age > 18) {
            System.out.println ("Adult");
        } else if (age < 18) {
            System.out.println ("Minor");
        } else {
            System.out.println ("Yet to be Major");
        }
    }
}

// Switch

char grade = 'A';

switch (grade) {
    case A : System.out.println ("Excellent"); break;
    case B :
    default : System.out.println ("Invalid day");
}


// Method that does not return anything

public class Car {
    String color;
    void drive () {
        System.out.println ("The car is driving");
    }
}

public class Main {
    public static void main (String[] args) {
        Car myCar = new Car();
        myCar.color = "Red";
        myCar.drive();
    }
}


// Encapsulation

class Human {
    private int age;
    private String name;

    public int getAge () {
        return age;
    }

    public void setAge (int age) {
        this.age = age;
    }
    
    public String getName () {
        return name;
    }

    public void setName (String name) {
        this.name = name;
    }
}

public class Demo {
    public static void main (String[] args) {
        Human obj = new Human();
        obj.setAge(30);
        obj.setName("Yeshwanth");

        System.out.println ("Hi" + obj.getName());
        System.out.println ("You are " + obj.getAge());
    }
}

// Inheritance

public class Calc {
    public int add (int a, int b) {
        return a+b;
    }

    public int sub (int a, int b) {
        return a-b;
    }
}

public class AdvCalc extends Calc {
    public int mul (int a, int b) {
        return a*b;
    }

    public int div (int a, int b) {
        return a/b;
    }
}

public class Demo {
    public static void main (String [] args) {

        AdvCalc obj = new AdvCalc();
        int r1 = obj.add(a:5, b:10);
        int r2 = obj.sub(a:6, b:11);
        int r3 = obj.mul(a:7, b:12);
        int r4 = obj.div(a:8, b:13);

        System.Out.println (r1 + "" + r2 + "" + r3 + "" + r4);
    }
}

public class VeryAdvCalc extends AdvCalc {
    public double power (int a, int b) {
        return math.pow(a,b);
    }
}

// Polymorphism

// Method Overloading
class Calculator {
    public int add(int a, int b) {
        return a+b;
    }
    public double add(double a, double b) {
        return a+b;
    }
}

public class Demo {
    public static void main (String[] args) {
        Calculator calc = new Calculator();
        System.out.println (calc.add(5, 10);
        System.out.println (calc.add(5.5, 6.5));
    }
}

// Method Overriding
class Employee {
    void work() {
        System.out.println ("Employee is working");
    }
}

class Developer extends Employee {
    void work() {
        System.out.println ("Developer writes code");
    }
}

class Manager extends Employee {
    void work() {
        System.out.println ("Manager manages team");
    }
}

public class Main {
    public static void main (String[] args) {
        Employee e1 = new Developer ();
        Employee e2 = new Manager ();
        e1.work();
        e2.work();
    }
}
// Same method work() but different results depending on object


// Abstraction

abstract class Car {
    public abstract void drive();
    public abstract void fly();
    public void playMusic() {
        System.out.println ("playMusic");
    }
}

abstract class WagonR extends Car {
    public void fly() {
        System.out.println ("Flying");
    }
}

class updatedWagonR extends WagonR {
    public void drive() {
        System.out.println ("Driving");
    }
}

public class Demo {
    public static void main (String[] args) {
        Car obj = new updatedWagonR();
        obj.drive();
        obj.fly();
        obj.playMusic();
    }
}


// Loops
// for
public class Main {
    public static void main (String[] args) {
        for (int i=0; i<=5; i++) {
            System.out.println (i);
        }
    }
}

// while
public class Main {
    public static void main (String[] args) {
        int i =1;
        while(i<=5) {
            System.out.println (i);
            i++;
        }
    }
}

// DoWhile
public class Main {
    public static void main (String[] args) {
        int i =1;
        do {
            System.out.println (i);
            i++;
        } while(i<=5);
    }
}

public class Main {
    public static void main (String[] args) {
        int i=1;
        do {
            System.out.println (i);
            i++;
        } while (i<=5);
    }
}

// foreach loop 
public class Main {
    public static void main (String[] args) {
        String [] fruits = {"Apple", "Banana", "Cherry"};

        for (String fruit : fruits) {
            System.out.println(fruit);
        }
    }
}

public class Main {
    public static void main (String[] args) {
        String[] fruits = {"Apple", "Banana", "Cherry"};

        for (String fruit: fruits){
            System.out.println (fruit);
        }
    }
}


// Jump statements

for (int i=1; i<=5; i++) {
    if (i==3) break;
    System.out.println(i);
}

public class Main {
    public static void main (String[] args) {
        for (int i=0; i<=5; i++) {
            if(i==4) continue;
            System.out.println(i);
        }
    }
}


// Arrays

int [] numbers = new int[5];
numbers[0] = 10;
numbers[1] = 20;
numbers[2] = 30;
numbers[3] = 40;
(or)
int num1 = 10;
int num2 = 20;
(or)
int[] nums = {10,20,30,40,50}

public class Main {
    public static void main (String[] args) {
        int[] nums = {10,20,30,40,50};
        System.out.println (nums[0]);
        System.out.println (nums[1]);
        System.out.println ("Array length:" + nums.length);
    }
}


String name = "Hello Java";
System.out.println (name.length());
System.out.println (name.charAt(0));
System.out.println (name.substring(0,5));
System.out.println (name.toUpperCase());
System.out.println (name.toLowerCase());
System.out.println (name.equals("Hello Java"));
System.out.println (name.equalsIgnoreCase("hello java"));

String n2 = name + "world";
System.out.println (name.contains("Java"));

// Basic Try Catch
 public class Main {
    public static void main (String[] args) {
        try {
            int result = 10/0;
        } catch(ArithmeticException e) {
            System.out.println("cannot divide by zero");
        }
    }
 }

 public class Main {
    public static void main (String[] args) {
        try {
            result = 10/0;
        } catch(ArithmeticException e) {
            System.out.println("caught:" + e.getMessage());
        }
    }
 }

//  Multiple catch blocks
public class Main {
    public static void main (String[] args) {
        try {
            int[] arr = {1,2,3};
            System.out.println(arr[5]);
        } catch(ArithmeticException e) {
        System.out.println ("Caught:" + e.getMessage());
        } catch(ArrayIndexOutOfBoundsException e) {
        System.out.println ("Caught:" + e.getMessage());
        }
    }
}

public class Main {
    public static void main (String[] args) {
        try {
            int[] arr = {1,2,3};
            System.out.println(arr[5]);
        } catch(ArithmeticException e) {
            System.out.println("caught:" + e.getMessage());
        } catch(ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught:" + e.getMessage());
        }
    }
}

// finally
public class Main {
    public static void main (String[] args) {
        try {
            result = 10/0;
        } catch(ArithmeticException e) {
            System.out.println ("Caught:" = e.getMessage());
        } finally {
            System.out.println ("this will always run cleanup");
        }
    }
}

// Throw and throws

// Example showing throw and throws
class AgeValidator {
    // Method declares that it might throw an exception
    public void checkAge(int age) throws Exception {
        if (age < 18) {
            // actually throwing an exception object
            throw new Exception("❌ Age must be at least 18 to vote!");
        } else {
            System.out.println("✅ You are eligible to vote.");
        }
    }
}

public class Demo {
    public static void main(String[] args) {
        AgeValidator validator = new AgeValidator();

        try {
            validator.checkAge(15);   // risky call
        } catch (Exception e) {
            System.out.println("Caught Exception: " + e.getMessage());
        }
    }
}

✅ Output
Caught Exception: ❌ Age must be at least 18 to vote!

// Another Example
class Test {
    public void riskyMethod() throws ArithmeticException {
        throw new ArithmeticException ("Cannot divide by zero");
    }
}

public class Main {
    pulic static void main (String[] args) {
        Test t = new Test();
        try {
            riskyMethod();
        } catch (ArithmeticException e) {
            System.out.println ("Caught" + e.getMessage());
        }
    }
}

// Again
class AgeValidator {
    public void checkAge(int age) throws Exception {
        if (age < 18) {
            throw new exception("Age must be at least 18 years to vote");
        } else {
            System.out.println("Eligible to vote");
        }
    }
}

public class Demo {
    public static void main (String[] args) {
        AgeValidator validator = new AgeValidator();
        try {
            validator.checkAge(15);
        } catch (Exception e) {
            System.out.println ("caught:" + e.getMessage());
        }
    }
}

// Another

class Test {
    public void riskyMethod() throws ArithmeticException {
        throw new ArithmeticException ("Custom divide by zero error");
    }
}

public class Main{
    public static void main (String[] args) {
        Test t = new Test();
        try {
            t.riskyMethod();
        } catch (ArithmeticException e) {
            System.out.println("Caught" + e.getMessage());
        }
    }
}

// Multi th reading

class MyThread extends Thread {
    public void run() {
        for (int i=1; i<=5; i++) {
            System.out.println ("Thread:" + i);
        }
    }
}

public class Main {
    public static void main (String[] args) {
        MyThread t1= new MyThread();
        t1.start();
    }
}

// Another time
class MyThread extends Thread {
    public void run () {
        for (int i=1; i<=5; i++) {
            System.out.println ("Thread:" + i );
        }
    }
}

public class Main {
    public static void main (String[] args) {
        MyThread t1= new MyThread();
        t1.start();
    }
}

// Implementing the runnable interface
class MyRunnable implements Runnable {
    public void run() {
        for (int i=1; i<=5; i++) {
            System.out.println("Runnable:" + i);
        }
    }
}

public class Main {
    public static void main (String[] args) {
        Thread t1 = new Thread(new MyRunnable());
        t1.start();
    }
}

// Another time
class MyRunnable extends Runnable {
    public void run() {
        for (int i=1; i<=5; i++) {
            System.out.println ("Runnable:" + i);
        }
    }
}

public class Main {
    public static void main (String[] args) {
        Thread t1 = new Thread(MyRunnable());
        t1.start();
    }
}

// Running multiple threads
class Task extends Thread {
    private String name;
    Task(String name) {this.name = name;}
    public void run() {
        for (int i=1; i<=3; i++) {
            System.out.println(name + "-count:" + i);
        }
    }
}

public class Main {
    pulic static void main(String[] args) {
        Task t1 = new Task("Thread A");
        Task t2 = new Task ("Thread B");
        t1.start();
        t2.start();
    }
}

//  Practise
// Control:
// conditional

public class Main {
    public static void main (String[] args) {
        int marks = 80;
        if (marks > 90) {
            System.out.println ("You have A grade");
        } else if (marks > 60) {
            System.out.println ("You have B grade");
        } else {
            System.out.println ("you have C grade");
        }
    }
}

public class Main {
    public static void main (String[] args) {
        int day = 3;
        switch (day) {
            case 1 : System.out.println ("Monday"); break;
            case 2 : System.out.println ("Tuesday"); break;
            case 3 : System.out.println ("wednesday") ; break;
            default : System.out.println ("invalid day"); break;
        }
    }
}

// Loops
// for loop
public class Main {
    public static void main (String[] args) {
        for (int i=0; i<=5; i++) {
            System.out.println (i);
        }
    }
}

// while loop
public class Main {
    public static void main (String[] args) {
        int i =1;
        while (i<=5) {
            System.out.println (i);
            i++;
        }
    }
}

// do while
public class Main {
    public static void main (String[] args) {
        int i =1;
        do {
            System.out.println (i);
            i++; 
        } while (i<5);
    }
}
// Again
public class Main {
    public static void main (String[] args) {
        int i =1;
        do {
            System.out.println (i);
            i++;
        } while (i<=5);
    }
}

// Jump
public class Main {
    public static void main (String[] args) {
        for (int i=0; i<=5; i++) {
            if (i==3) break;
            System.out.println(i);
        }
    }
}

// continue
public class Main {
    public static void main (String[] args) {
        for (int i = 0; i<=5; i++) {
            if (i==3) continue;
            System.out.println(i);
        }
    }
}

// for each loop
public class Main {
    public static void main (String[] args) {
        String[] fruits = {"apple", "banana", "carrot"};
        for (String fruit: fruits) {
            System.out.println (fruit);
        }
    }
}

public class Main {
    public static void main (String[] args) {
        String[] fruits = {"apple", "banana", "carrot"};
        for (String fruit: fruits) {
            System.out.println (fruit);
        }
    }
}

// Encapsulation

class Employee {
    private int age;
    private String name;
    private double salary;

    // Getter and setter for age
    public String getName () {
        return name;
    }

    public void setName (String name) {
        this.name = name;
    }

    public int getAge () {
        return age;
    }

    public void setAge (int age) {
        this.age = age;
    }

pulic class Demo {
    public static void main (String[] args) {
        Employee obj = new Employee();
        obj.setName("Yeshwanth");
        obj.setAge(20);
        obj.setSalary(1500.25);

        System.out.println ("value": obj.getName());
    }
}

// Another
class ClassName {

    private dataType FieldName;

    public dataType getFieldName() {
        return FieldName;
    }

    public void setFieldName ( dataType FieldName){
        this.FieldName = FieldName;
    }
}

pulic class Demo {
    public static void main (String[] args) {
        ClassName obj = new ClassName();
        obj.setFieldName("Yeshwanth");
        System.out.println ("value": + obj.getFieldName());
    }
}

// Inheritance

class Parent {
    String parentField;

    void displayParent() {
        System.out.println ("Parent field" + parentField);
    }
}
class Child extends Parent {
    String childField;

    void displayChild() {
        System.out.println ("Child field" + childField);
    }
}

public class Demo {
    public static void main (String[] args) {
        Child obj = new Child();
        obj.parentField = "I belong to parent";
        obj.childField = "I belong to child";
        obj.displayParent();
        obj.displayChild();
    }
}

// Again
class ParentClass {
    String ParentField;

    void displayParent() {
        System.out.println("Parent field:" + parentField);
    }
}
class ChildClass extends ParentClass {
    String childField;

    void displayChild() {
        System.out.println ("Child field:" = childField);
    }
}

public class Main {
    public static void main (String[] args) {
        ChildClass obj = new ChildClass();
        obj.ParentField = "I belong to parent";
        obj.childField = "I belong to child";
        obj.displayParent();
        obj.displayChild();
    }
}

// Method Overloading
class Animal {
    void sound() {
        System.out.println ("The Animal sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println ("The dog  barks");

    }
}

class Cat extends Animal {
    @Override
    void sound () {
        System.out.println ("The cat sounds");
    }
}

public class Main {
    public static void main (String[] args) {
        Animal a1 = new Dog();
        Animal a2 = new Cat();
        a1.sound();
        a2.sound();
    }
}

// Abstraction

abstract class Car {
    public abstract void drive();
    public abstract void fly();
    public void playMusic() {
        System.out.println ("playing music");
    }
}

abstract class WagonR extends Car {
    public void drive() {
        System.out.println ("Driving");
    }
}

class Hyundai extends WagonR {
    public void fly() {
        System.out.println ("Flying");
    }
}

public class Main {
    public static void main (String[] args) {
    Car obj = new Hyundai();
    obj.drive();
    obj.fly();
    }
}

// Exception Handling
public class Main {
    public static void main (String[] args) {
        try {
            int result = 10/0;
        } catch (ArithmeticException e) {
            System.out.println ("Caught:" + e.getMessage());
        }
    }
}
// Multiple
public class Main {
    public static void main (String[] args) {
        try {
            int[] arr = {1,2,3};
            System.out.println(arr[5]);
        } catch (ArithmeticException e) {
            System.out.println ("Math error");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println ("Caught:" + e.getMessage());
        }
    }
}
// finally
public class Main {
    public static void main (String[] args) {
        try {
            int result = 10/0;
        } catch (ArithmeticException e) {
            System.out.println ("Error:" + e.getMessage());
        } finally {
            System.out.println ("This will always run cleanup");
        }
    }
}

// throw and throws
class AgeValidator {
    public void checkAge (int age) throws Exception {
        if (age < 18) {
            Throw new Exception ("age must be 18");
        } else {
            System.out.println ("You are eligible to vote");
        }
    }
}

public class Demo {
    public static void main (String[] args) {
        AgeValidator validator = new AgeValidator();
        try {
            validator.checkAge(15);
        } catch (Exception e) {
            System.out.println ("Caught:" + e.getMessage());
        }
    }
}

// Again
class AgeValidator {
    public void checkAge (int age) throws Exception {
        if (age < 18) {
            throw new exception ("age must be 18");
        } else {
            System.out.println ("You are eligible to vote");
        }
    }
}

public class Demo {
    public static void main (String[] args) {
        AgeValidator validator = new AgeValidator();
        try {
            validator.checkAge(15);
        } catch (Exception e) {
            System.out.println ("Caught exception:" + e.getMessage());
        }
    }
}

// Multithreading
class MyThread extends Thread {
    public void run () {
        for (int i = 1; i<=5; i++) {
            System.out.println ("Thread:" + i);
        }
    }
}

public class Main {
    public static void main (String[] args) {
        MyThread t1 = new MyThread();
        t1.start();
    }
}
// Again
class MyThread extends Thread {
    public void run() {
        for (int i =1 ; i<= 5 ; i++) {
            System.out.println ("Thread:" + i); 
        }
    }
}
public class Main {
    public static void main (String[] args) {
        MyThread t1 = new MyThread();
        t1.start();
    }
}

// Implementing the runnable interface
class MyRunnable implements Runnable {
    public void run () {
        for(int i =0 ; i<=5; i++) {
            System.out.println ("MyRunnable:" + i);
        }
    }
}
public class Main {
    public static void main (String[] args) {
        MyRunnable Runnable = new MyRunnable();
        Thread t1 = new Thread(Runnable);
        t1.start();
    }
}

// Running Multiple threads
class Task extends Thread {
    private String name;
    Task(String name) {this.name = name ;}

    public void run() {
        for (int i=1; i<=3; i++) {
            System.out.println(name + "-count" + i);
        }
    }
}
public class Main {
    public static void main (String[] args){
        Task t1 = new Task ("Thread A");
        Task t2 = new Task ("Thread B");
        t1.start();
        t2.start();
    }
}


// Array List

public class ListExample {
    public static void main (String[] args) {
        List <String> fruits = new ArrayList<>();
        List <String> fruits = new ArrayList<>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        fruits.add("Banana");

        System.out.println ("Fruits:" + fruits);
        System.out.println ("Element at index 1:" + fruits.get(1));

        fruits.set (2, "Orange");
        fruits.remove ("Banana");

        fruits.add (1, "Grapes");
        System.out.println ("Fruits:" + fruits.contains("Mango"));
        System.out.println ("Is the list Empty?" + fruits.isEmpty());

        fruits.add ("Apple");
        System.out.println ("First apple index:" + fruits.indexOf("Apple"));
        System.out.println ("Last index of apple:" + fruits.lastIndexOf("Apple"));
        fruits.clear();

        for (String fruit : fruits) {
            System.out.println (fruit);
        }

        for (int i = 0; i < fruits.size(); i++) {
            System.out.println(fruits.get(i));
        }

    }
}

// LinkedList
public class LinkedListExample {
    public static void main(String[] args) {
        LinkedList<String> cities = new LinkedList<>();

        cities.add("Dallas");
        cities.add("Austin");
        cities.add("Houston");
        cities.add("San Antonio");

        System.out.println("Cities: " + cities);

        cities.add(2, "Plano");
        cities.addFirst("El Paso");
        cities.addLast("Galveston");

        System.out.println("After adding more cities: " + cities);

        cities.remove("Austin");
        cities.removeFirst();
        cities.removeLast();

        System.out.println("After removing cities: " + cities);
        System.out.println("First city: " + cities.getFirst());
        System.out.println("Last city: " + cities.getLast());

        for (String city : cities) {
            System.out.println(city);
        }
    }
}


// Stack

public class StackExample {
    public static void main(String[] args) {
        Stack<String> stack = new Stack<>();

        stack.push("Apple");
        stack.push("Banana");
        stack.push("Mango");

        System.out.println("Stack: " + stack);
        System.out.println("Top element: " + stack.peek());
        System.out.println("Popped element: " + stack.pop());
        System.out.println("Stack after pop: " + stack);
        System.out.println("Is stack empty? " + stack.isEmpty());
    }
}

// Hash set


public class HashSetExample {
    public static void main(String[] args) {
        Set<String> names = new HashSet<>();

        names.add("Yeshwanth");
        names.add("Ravi");
        names.add("Anil");
        names.add("Ravi"); 
        names.add(null);

        System.out.println("Names: " + names);
        System.out.println("Size: " + names.size());
        System.out.println("Contains 'Anil'? " + names.contains("Anil"));

        names.remove("Ravi");
        System.out.println("After removing Ravi: " + names);

        for (String name : names) {
            System.out.println(name);
        }
    }
}

// Tree Set

public class TreeSetExample {
    public static void main(String[] args) {
        Set<Integer> numbers = new TreeSet<>();

        numbers.add(50);
        numbers.add(30);
        numbers.add(10);
        numbers.add(20);
        numbers.add(10);

        System.out.println("Sorted numbers: " + numbers);
    }
}

// Queue with LinkedList

public class QueueExample {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<>();

        queue.offer("Yeshwanth");
        queue.offer("Ravi");
        queue.offer("Anil");
        queue.offer("Kiran");

        System.out.println("Queue: " + queue);
        System.out.println("Head: " + queue.peek());
        System.out.println("Removed: " + queue.poll());
        System.out.println("After removing: " + queue);

        queue.offer("Manoj");
        System.out.println("After adding Manoj: " + queue);


        while (!queue.isEmpty()) {
            System.out.println("Processing: " + queue.poll());
        }
    }
}

// Priority Queue

public class PriorityQueueExample {
    public static void main(String[] args) {
        Queue<Integer> pq = new PriorityQueue<>();

        pq.offer(30);
        pq.offer(10);
        pq.offer(50);
        pq.offer(20);

        System.out.println("PriorityQueue: " + pq);
        System.out.println("Head: " + pq.peek());
        System.out.println("Removed: " + pq.poll());
        System.out.println("After removal: " + pq);
    }
}

// Double ended queue

public class ArrayDequeExample {
    public static void main(String[] args) {
        Deque<String> dq = new ArrayDeque<>();

        dq.offer("A");
        dq.offer("B");
        dq.offer("C");

        System.out.println("Deque:" + dq);

        dq.offerFirst("Start");
        dq.offerLast("End");
        System.out.println("After adding both end:" + dq);
        dq.pollFirst();
        dq.pollLast();
        System.out.println("After removing both end:" + dq);
    }
}


// Hash Map


public class HashMapExample {
    public static void main(String[] args) {
        Map<Integer, String> students = new HashMap<>();

        students.put(101, "Yeshwanth");
        students.put(102, "Ravi");
        students.put(103, "Anil");
        students.put(104, "Ravi");
        students.put(null, "Unknown");

        System.out.println("Students: " + students);
        System.out.println("Student with ID 102: " + students.get(102));
        students.remove(103);
        System.out.println("Contains key 101? " + students.containsKey(101));
        System.out.println("Contains value 'Ravi'? " + students.containsValue("Ravi"));

        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }
    }
}


// Tree Map
public class TreeMapExample {
    public static void main(String[] args) {
        Map<String, Integer> scores = new TreeMap<>();

        scores.put("Anil", 88);
        scores.put("Ravi", 92);
        scores.put("Yeshwanth", 95);
        scores.put("Kiran", 85);
        System.out.println("Scores (Sorted by Name): " + scores);
    }
}

// Linked Hash Map

public class LinkedHashMapExample {
    public static void main(String[] args) {
        Map<Integer, String> cities = new LinkedHashMap<>();

        cities.put(3, "Dallas");
        cities.put(1, "Austin");
        cities.put(2, "Houston");
        System.out.println("Cities: " + cities);
    }
}


// Lambda Example
public class LambdaExample {
    public static void main(String[] args) {
        Runnable oldRunnable = new Runnable() {
            @Override
            public void run() {
                System.out.println("Running using anonymous class...");
            }
        };
        oldRunnable.run();

        Runnable lambdaRunnable = () -> System.out.println("Running using Lambda Expression!");
        lambdaRunnable.run();

        Thread t = new Thread(() -> System.out.println("Thread is running via Lambda!"));
        t.start();
    }
}

// Stream Api 

public class StreamExample {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50, 60);

        List<Integer> filtered = numbers.stream()
                                        .filter(n -> n > 25)
                                        .collect(Collectors.toList());
        System.out.println("Filtered (n > 25): " + filtered);

        List<Integer> doubled = numbers.stream()
                                       .map(n -> n * 2)
                                       .collect(Collectors.toList());
        System.out.println("Doubled values: " + doubled);

        List<Integer> sorted = numbers.stream()
                                      .sorted()
                                      .collect(Collectors.toList());
        System.out.println("Sorted: " + sorted);

        System.out.print("Numbers: ");
        numbers.stream().forEach(n -> System.out.print(n + " "));
        System.out.println();

        int sum = numbers.stream()
                         .reduce(0, (a, b) -> a + b);
        System.out.println("Sum: " + sum);
    }
}
