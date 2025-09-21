package secondLab;

import java.util.NoSuchElementException;

/**
 * Простой двусвязный список с дженериками.
 * Операции:
 * - push(T v)    : добавить в конец
 * - pop()        : убрать из конца и вернуть значение
 * - unshift(T v) : добавить в начало
 * - shift()      : убрать из начала и вернуть значение
 */
public class DoublyLinkedList<T> {

    /**
     * Узел списка: хранит значение и ссылки на соседей
     */
    private static class Node<E> {
        E value;
        Node<E> prev;
        Node<E> next;

        Node(E value) {
            this.value = value;
        }
    }

    private Node<T> head;  // первый элемент
    private Node<T> tail;  // последний элемент
    private int size;      // текущее количество элементов

    /**
     * Добавить элемент в конец (как push в стеке/очереди)
     */
    public void push(T value) {
        Node<T> node = new Node<>(value);
        if (tail == null) {           // список пуст
            head = tail = node;
        } else {
            tail.next = node;
            node.prev = tail;
            tail = node;
        }
        size++;
    }

    /**
     * Удалить и вернуть последний элемент (как pop со стека)
     */
    public T pop() {
        if (tail == null) throw new NoSuchElementException("Список пуст");
        T val = tail.value;
        tail = tail.prev;
        if (tail == null) {           // список стал пустым
            head = null;
        } else {
            tail.next = null;
        }
        size--;
        return val;
    }

    /**
     * Добавить элемент в начало
     */
    public void unshift(T value) {
        Node<T> node = new Node<>(value);
        if (head == null) {           // список пуст
            head = tail = node;
        } else {
            node.next = head;
            head.prev = node;
            head = node;
        }
        size++;
    }

    /**
     * Удалить и вернуть первый элемент
     */
    public T shift() {
        if (head == null) throw new NoSuchElementException("Список пуст");
        T val = head.value;
        head = head.next;
        if (head == null) {           // список стал пустым
            tail = null;
        } else {
            head.prev = null;
        }
        size--;
        return val;
    }

    /**
     * Текущее количество элементов
     */
    public int size() {
        return size;
    }

    /**
     * Пуст ли список
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Удобный вывод для отладки
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<T> cur = head;
        while (cur != null) {
            sb.append(cur.value);
            if (cur.next != null) sb.append(", ");
            cur = cur.next;
        }
        sb.append("]");
        return sb.toString();
    }

    // Пример использования
    public static void main(String[] args) {
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.push("B");
        list.unshift("A"); // [A, B]
        list.push("C");    // [A, B, C]
        System.out.println(list);     // [A, B, C]
        System.out.println(list.shift()); // A -> [B, C]
        System.out.println(list.pop());   // C -> [B]
        System.out.println(list.size());  // 1
        System.out.println(list.isEmpty());// false
        System.out.println(list);         // [B]
    }
}
