package by.bch.stations;

import java.util.List;

/** Интерфейс стратегии форматирования отчёта. */
public interface ReportFormat {
    String format(List<Station> stations);
}