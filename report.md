# Лабораторная работа №5. Отчёт

**Вариант 3.** Шаблоны для диаграммы: Singleton, Strategy. Класс для правки: ReportPrinter. Новый элемент: формат json.

## 1. Поиск шаблонов проектирования в проекте

### Singleton — класс `Config`
- **Фрагмент кода:**
```java
private static Config instance;
private Config() {}
public static Config getInstance() {
    if (instance == null) instance = new Config();
    return instance;
}