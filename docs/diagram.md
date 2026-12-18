classDiagram
class Config {
-static Config instance
-Config()
+static Config getInstance()
+getDivisionName() String
}

    class TariffStrategy {
        <<interface>>
        +cost(int wagons) double
    }

    class StandardTariff {
        +cost(int wagons) double
    }

    class DiscountTariff {
        +cost(int wagons) double
    }

    class TariffCalculator {
        -TariffStrategy strategy
        +TariffCalculator(TariffStrategy)
        +setStrategy(TariffStrategy)
        +calculate(int wagons) double
    }

    class ReportFormat {
        <<interface>>
        +format(List~Station~) String
    }

    class TextFormat
    class CsvFormat
    class HtmlFormat
    class JsonFormat

    class ReportPrinter {
        -Map~String, ReportFormat~ formats
        +print(List~Station~, String) String
    }

    Config <.. Main : getInstance()
    note for Config "Singleton: единственный экземпляр"

    TariffStrategy <|.. StandardTariff
    TariffStrategy <|.. DiscountTariff
    TariffCalculator o-- TariffStrategy : стратегия
    note for TariffStrategy "Strategy: подменяемый способ расчёта"

    ReportFormat <|.. TextFormat
    ReportFormat <|.. CsvFormat
    ReportFormat <|.. HtmlFormat
    ReportFormat <|.. JsonFormat
    ReportPrinter o-- ReportFormat : использует