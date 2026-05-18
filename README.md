# Демонстрация Happens-before в Java

### Основные примеры:
- [SingleThreadDemo.java](src/main/java/org/gulash/demo/happensbefore/SingleThreadDemo.java): Правило последовательности программ (Program Order Rule).
- [VolatileDemo.java](src/main/java/org/gulash/demo/happensbefore/VolatileDemo.java): Правило volatile-переменных. Гарантия видимости и барьеры памяти.
- [SynchronizedDemo.java](src/main/java/org/gulash/demo/happensbefore/SynchronizedDemo.java): Правило монитора (Monitor Lock Rule). Синхронизация через `synchronized` и `ReentrantLock`.
- [ThreadLifecycleDemo.java](src/main/java/org/gulash/demo/happensbefore/ThreadLifecycleDemo.java): Правила старта (`start()`) и завершения (`join()`) потоков.
- [FinalFieldDemo.java](src/main/java/org/gulash/demo/happensbefore/FinalFieldDemo.java): Правило финальных полей и безопасная публикация объектов.


| Ситуация                          | Инструмент                       | Happens-before через |
|-----------------------------------|----------------------------------|----------------------|
| Простой флаг остановки            | `volatile boolean`               | Volatile rule        |
| Счётчик из нескольких потоков     | `AtomicInteger`                  | CAS + volatile       |
| Сложный критический раздел        | `synchronized` / `ReentrantLock` | Monitor rule         |
| Передача данных в новый поток     | `Thread.start()`                 | Thread start rule    |
| Ожидание завершения               | `Thread.join()`                  | Thread join rule     |
| Публикация иммутабельного объекта | `final` поле                     | Final field rule     |
