package org.project.owner;

import org.junit.jupiter.api.Test;

/**
 * Смоук-тест модуля.
 * <p>
 * {@code @SpringBootTest} намеренно выключен: подъём контекста требует живой PostgreSQL,
 * а тестовой инфраструктуры (Testcontainers / H2-профиля) в проекте пока нет.
 * Как только появится тестовый контур — этот тест должен стать полноценной проверкой
 * загрузки Spring-приложения.
 */
class OwnerServiceApplicationTest {

    @Test
    void contextLoads() {
    }
}
