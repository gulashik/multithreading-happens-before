package org.gulash.demo.happensbefore;

import java.util.HashMap;
import java.util.Map;

/**
 * <h3>Демонстрация правила Final Field Rule (Safe Publication).</h3>
 *
 * <p>После завершения конструктора объекта, значения его <b>final</b> полей
 * гарантированно видны другим потокам без явной синхронизации.</p>
 *
 * <b>Суть и Особенности:</b>
 * JMM гарантирует, что если объект опубликован (стал доступен другим потокам),
 * то его final-поля уже инициализированы. Для обычных (не-final) полей такой
 * гарантии нет: другой поток может увидеть "частично сконструированный" объект,
 * где поле еще равно значению по умолчанию (например, 0 или null).
 *
 * <b>Важность:</b>
 * Это основа неизменяемых (Immutable) объектов в Java. Неизменяемые объекты
 * потокобезопасны по определению (если все их поля final и сами объекты в полях тоже immutable).
 *
 * <b>Почему так нужно делать:</b>
 * Использование {@code final} повышает надежность и позволяет JVM делать агрессивные оптимизации.
 *
 * <b>Best-practices:</b>
 * 1. Делайте поля {@code final} везде, где это возможно.
 * 2. Не допускайте "утечки" ссылки {@code this} из конструктора до его завершения.
 *
 * <b>Пример использования:</b>
 * <pre>{@code
 * FinalFieldDemo demo = new FinalFieldDemo(42);
 * // В другом потоке
 * System.out.println(demo.getValue()); // Всегда 42
 * }</pre>
 *
 * <b>Подводные камни:</b>
 * Если в {@code final} поле хранится ссылка на изменяемый объект (например, {@code HashMap}),
 * то само поле (ссылка) будет видно корректно, но содержимое {@code HashMap} — нет.
 * Нужно использовать {@code Collections.unmodifiableMap} или иную синхронизацию.
 */
public class FinalFieldDemo {

    private final int value;
    private final Map<String, String> data;

    public FinalFieldDemo(int value) {
        this.value = value; // HB завершению конструктора
        this.data = new HashMap<>();
        this.data.put("key", "safe");
        // ВАЖНО: После выхода из конструктора, 'value' и 'data' (ссылка) зафиксированы.
    }

    public int getValue() {
        return value;
    }

    public String getData(String key) {
        return data.get(key);
    }
}
