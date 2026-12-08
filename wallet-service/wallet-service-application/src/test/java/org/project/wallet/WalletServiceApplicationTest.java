package org.project.wallet;

import org.junit.jupiter.api.Test;

/**
 * Смоук-тест модуля.
 * <p>
 * Раньше назывался {@code WalletServiceApplication} — то есть не совпадал с конвенцией имён surefire
 * ({@code *Test}) и молча не выполнялся вообще. Переименован.
 * <p>
 * {@code @SpringBootTest} намеренно выключен: подъём контекста требует живой PostgreSQL,
 * а тестовой инфраструктуры (Testcontainers / H2-профиля) в проекте пока нет.
 * Как только появится тестовый контур — этот тест должен стать полноценной проверкой
 * загрузки Spring-приложения.
 */
class WalletServiceApplicationTest {

    @Test
    void contextLoads() {
    }
}
