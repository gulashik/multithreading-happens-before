package org.gulash.demo.happensbefore;

/**
 * <h3>Демонстрация правил Thread Start и Thread Join.</h3>
 *
 * <p>1. Вызов {@code thread.start()} <b>happens-before</b> любое действие в этом потоке.</p>
 * <p>2. Любое действие в потоке <b>happens-before</b> успешный возврат из {@code thread.join()} в другом потоке.</p>
 *
 * <b>Суть:</b>
 * Эти правила гарантируют, что данные, подготовленные ПЕРЕД запуском потока, будут ему видны.
 * А также, что результаты работы потока будут видны ПОСЛЕ его завершения через join.
 *
 * <b>Best-practices:</b>
 * Используйте {@code join()} для агрегации результатов параллельных вычислений без необходимости в {@code volatile}.
 *
 * <b>Пример использования:</b>
 * <pre>{@code
 * ThreadLifecycleDemo demo = new ThreadLifecycleDemo();
 * demo.runStartExample();
 * demo.runJoinExample();
 * }</pre>
 *
 * <b>Подводные камни:</b>
 * Если поток завершился, но вы не вызвали {@code join()} (или иную HB-связку),
 * изменения могут быть не видны сразу другим потокам.
 */
public class ThreadLifecycleDemo {

    private int data = 0;

    /**
     * Пример Thread Start Rule.
     */
    public void runStartExample() throws InterruptedException {
        data = 100; // Подготовка данных
        Thread t = new Thread(() -> {
            // Гарантированно увидит data == 100
            System.out.println("Data in thread: " + data);
        });
        t.start(); // HB всем действиям внутри t
        t.join();
    }

    /**
     * Пример Thread Join Rule.
     */
    public void runJoinExample() throws InterruptedException {
        Thread t = new Thread(() -> {
            data = 200; // Изменение данных в потоке
        });
        t.start();
        t.join(); // Действия в t HB возврату из join()
        // Гарантированно видим data == 200
        System.out.println("Data after join: " + data);
    }
}
