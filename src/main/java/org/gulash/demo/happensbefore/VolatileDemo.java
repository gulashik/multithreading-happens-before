package org.gulash.demo.happensbefore;

/**
 * <h3>Демонстрация правила Volatile Variable Rule.</h3>
 *
 * <p>Запись в volatile-переменную <b>happens-before</b> чтение из этой же переменной.</p>
 *
 * <b>Суть и Особенности:</b>
 * Volatile не только гарантирует видимость самой переменной, но и создает "барьер памяти" (memory barrier).
 * Все записи, сделанные потоком ДО записи в volatile-переменную, становятся видимыми любому потоку
 * ПОСЛЕ чтения им этой же volatile-переменной.
 *
 * <b>Почему так нужно делать:</b>
 * Это "легковесный" способ синхронизации. Он дешевле, чем {@code synchronized}, так как не вызывает
 * блокировку потока и контекстное переключение.
 *
 * <b>Best-practices:</b>
 * 1. Используйте volatile для флагов состояния (например, {@code volatile boolean stop}).
 * 2. Помните, что volatile <b>не обеспечивает атомарность</b> сложных операций (например, {@code i++}).
 * 3. Используйте для публикации объектов, которые после публикации не меняются.
 *
 * <b>Частые проблемы:</b>
 * Попытка использовать volatile для инкремента. Решение: {@code AtomicInteger} или {@code synchronized}.
 *
 * <b>Пример использования:</b>
 * <pre>{@code
 * VolatileDemo demo = new VolatileDemo();
 * new Thread(demo::writer).start();
 * new Thread(demo::reader).start();
 * }</pre>
 *
 * <b>Подводные камни:</b>
 * Не гарантирует атомарность. Если два потока одновременно делают {@code counter++}, один инкремент может потеряться.
 */
public class VolatileDemo {

    private int nonVolatileValue = 0;
    private volatile boolean ready = false;

    /**
     * Поток-писатель устанавливает данные и затем поднимает флаг ready.
     */
    public void writer() {
        nonVolatileValue = 42; // (1) Обычная запись
        ready = true;          // (2) Volatile запись. (1) HB (2)
    }

    /**
     * Поток-читатель ждет флага ready.
     */
    public void reader() {
        if (ready) {           // (3) Volatile чтение. (2) HB (3)
            // Благодаря транзитивности HB (1 -> 2 -> 3), мы гарантированно видим nonVolatileValue == 42
            assert nonVolatileValue == 42;
        }
    }
}
