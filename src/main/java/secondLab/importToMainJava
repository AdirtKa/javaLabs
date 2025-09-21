package org.example;

import secondLab.BookStore;
import secondLab.CoinChanger;
import secondLab.DoublyLinkedList;

import java.util.*;


//ДЕМОНСТРАЦИЯ ДЛЯ ВТОРОЙ РАБОТЫ
public class Main {
    public static void main(String[] args) {
        // Демонстрация разменного аппарата
        List<Integer> coins = Arrays.asList(1, 5, 10, 25, 100);
        System.out.println("Размен 15: " + CoinChanger.makeChange(coins, 15)); // {10=1, 5=1}
        System.out.println("Размен 40: " + CoinChanger.makeChange(coins, 40)); // {25=1, 10=1, 5=1}

        // Демонстрация корзины книг (пример из условия)
        List<Integer> basket = new ArrayList<>();
        add(basket, 1, 2);
        add(basket, 2, 2);
        add(basket, 3, 2);
        add(basket, 4, 1);
        add(basket, 5, 1);
        System.out.println("Стоимость корзины: " + BookStore.calculateBasketCost(basket)); // 2560

        // Ещё несколько проверок
        System.out.println(BookStore.calculateBasketCost(Arrays.asList(1)));                 // 400
        System.out.println(BookStore.calculateBasketCost(Arrays.asList(1, 2)));              // 760
        System.out.println(BookStore.calculateBasketCost(Arrays.asList(1, 2, 3, 4, 5)));     // 1500

        //Демонстрация списка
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

    private static void add(List<Integer> list, int bookId, int copies) {
        for (int i = 0; i < copies; i++) list.add(bookId);
    }

}