package org.gulash.demo.happensbefore;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * <h3>Демонстрация правила Monitor Lock Rule.</h3>
 *
 * <p>Освобождение мьютекса (unlocking a monitor) <b>happens-before</b>
 * последующий захват этого же мьютекса (locking the same monitor).</p>
 *
 * <b>Суть и Особенности:</b>
 * Когда поток выходит из {@code synchronized} блока или вызывает {@code lock.unlock()},
 * все его изменения в памяти "сбрасываются" в основную память. Когда другой поток
 * заходит в {@code synchronized} блок по тому же объекту (или {@code lock.lock()}),
 * он "подтягивает" актуальные значения из памяти.
 *
 * <b>Важность:</b>
 * Это фундаментальный механизм обеспечения взаимного исключения (mutual exclusion) и видимости.
 *
 * <b>Best-practices:</b>
 * 1. Всегда синхронизируйтесь по одному и тому же объекту-монитору (final объект).
 * 2. Держите критические секции как можно короче для повышения производительности.
 * 3. Используйте {@code try-finally} при работе с {@code ReentrantLock}.
 *
 * <b>Пример использования:</b>
 * <pre>{@code
 * SynchronizedDemo demo = new SynchronizedDemo();
 * // Поток 1
 * demo.increment();
 * // Поток 2
 * int val = demo.getValue();
 * }</pre>
 *
 * <b>Подводные камни:</b>
 * 1. Синхронизация по разным объектам не создает HB-связи.
 * 2. Deadlocks (взаимные блокировки) при неправильном порядке захвата нескольких мониторов.
 */
public class SynchronizedDemo {

    private int counter = 0;
    private final Object lock = new Object();
    private final Lock reentrantLock = new ReentrantLock();

    /**
     * Использование классического synchronized.
     */
    public void increment() {
        synchronized (lock) { // Захват монитора
            counter++;
        } // Освобождение монитора (HB следующему захвату)
    }

    /**
     * Использование ReentrantLock.
     * Правила HB для Lock идентичны правилам для монитора.
     */
    public void incrementWithLock() {
        reentrantLock.lock();
        try {
            counter++;
        } finally {
            reentrantLock.unlock(); // HB следующему lock()
        }
    }

    /**
     * Чтение значения также должно быть синхронизировано для гарантии видимости.
     */
    public int getCounter() {
        synchronized (lock) {
            return counter;
        }
    }
}
