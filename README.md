# Демонстрация Happens-before в Java

### Основные примеры:
- [SingleThreadDemo.java](src/main/java/org/gulash/demo/happensbefore/SingleThreadDemo.java): Правило последовательности программ (Program Order Rule).
- [VolatileDemo.java](src/main/java/org/gulash/demo/happensbefore/VolatileDemo.java): Правило volatile-переменных. Гарантия видимости и барьеры памяти.
- [SynchronizedDemo.java](src/main/java/org/gulash/demo/happensbefore/SynchronizedDemo.java): Правило монитора (Monitor Lock Rule). Синхронизация через `synchronized` и `ReentrantLock`.
- [ThreadLifecycleDemo.java](src/main/java/org/gulash/demo/happensbefore/ThreadLifecycleDemo.java): Правила старта (`start()`) и завершения (`join()`) потоков.
- [FinalFieldDemo.java](src/main/java/org/gulash/demo/happensbefore/FinalFieldDemo.java): Правило финальных полей и безопасная публикация объектов.
