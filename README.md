# Лабораторна робота №2: XML обробка (Military Aircraft)

Java-додаток для парсингу, валідації та трансформації даних про військові літаки з використанням стандартних XML-технологій.


Проект повністю покриває умови завдання:
-  **XML & XSD**: Створено структуру з використанням `complexType`, `simpleType`, `restriction`, `enumeration` та атрибутів (`id`).
-  **3 Парсери**: Реалізовано **DOM**, **SAX** та **StAX** .
-  **Валідація**: Перевірка XML файлу за схемою XSD перед парсингом.
-  **Сортування**: Використано `Comparator` (сортування за Типом, потім за Ціною).
-  **XSLT**: Трансформація XML у згрупований вигляд (групування літаків за категорією).
-  **Unit Tests**: Покриття тестами всіх парсерів та логіки валідації.
-  **Logging**: Налаштовано SLF4J + Logback.

### Запуск тестів
Щоб перевірити коректність роботи всіх парсерів:
Run `src/test/java/ua/edu/lab2/ParserTest.java`

## 📊 Приклад роботи

**Вхідний XML:**
```xml
<Plane id="f16">
    <Type>винищувач</Type>
    <Price>18000000</Price>
    ...
</Plane>

Результат XSLT (planes_grouped.xml):

<Group category="винищувач">
    <AircraftSummary>
        <Model>F-16 Fighting Falcon</Model>
        <Price>18000000</Price>
    </AircraftSummary>
</Group>