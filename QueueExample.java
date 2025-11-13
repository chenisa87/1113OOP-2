import java.util.LinkedList;

class MyQueue<T> {
    private LinkedList<T> queue;

    public MyQueue() {
        queue = new LinkedList<>();
    }

    // 入隊：將元素加入尾端
    public void enqueue(T item) {
        queue.addLast(item);
    }

    // 出隊：移除並回傳頭部元素
    public T dequeue() {
        if (queue.isEmpty()) {
            return null; // 或可拋出例外 throw new NoSuchElementException();
        }
        return queue.removeFirst();
    }

    // 檢查是否為空
    public boolean isEmpty() {
        return queue.isEmpty();
    }

    // 取得元素數量
    public int size() {
        return queue.size();
    }
}

public class QueueExample {
    public static void main(String[] args) {
        MyQueue<Integer> intQueue = new MyQueue<>();
        intQueue.enqueue(10);
        intQueue.enqueue(20);
        intQueue.enqueue(30);

        System.out.println("Dequeue: " + intQueue.dequeue()); // 10
        System.out.println("Size: " + intQueue.size());       // 2
        System.out.println("IsEmpty: " + intQueue.isEmpty()); // false

        MyQueue<Person> people = new MyQueue<>();
        people.enqueue(new Person("Alice", 18));
        people.enqueue(new Person("Bob", 20));

        System.out.println("Dequeue person: " + people.dequeue());
    }
}

// 以下請不要修改
// ---------------------------------------------------------------------------------
class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}
// ---------------------------------------------------------------------------------
