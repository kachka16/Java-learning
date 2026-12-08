# Завдання 1. Цикл while

## Умова завдання
1. Використовуючи цикл `while`, вивести зворотний відлік від `10` до `1`, а після завершення циклу вивести слово `"Старт!"`.
2. Порахувати за допомогою `while` суму всіх цілих чисел від `1` до `100` та вивести підсумкове значення.
```java
public class WhileLoops {
    public static void main(String[] args) {
        // 1. Зворотний відлік від 10 до 1
        int number = 10;
        while (number > 0) {
            System.out.println(number);
            number--;
        }
        System.out.println("Старт!\n");

        // 2. Сума цілих чисел від 1 до 100
        int number2 = 1;
        int sum = 0;
        while (number2 <= 100) {
            sum += number2;
            number2++;
        }
        System.out.println("Сума чисел: " + sum);
    }
}
```
