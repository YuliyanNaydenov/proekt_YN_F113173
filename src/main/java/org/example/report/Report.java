package org.example.report;

import org.example.FileUtil;
import org.example.dao.TransportDao;
import org.example.dto.DriverIncomeDto;
import org.example.dto.DriverTransportCountDto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Report {
        public static void OverallReport(
                LocalDate from,
                LocalDate to,
                String fileName
        ) {

            List<String> lines = new ArrayList<>();

            lines.add("===== GENERAL TRANSPORT REPORT =====");
            lines.add("");

            // Общ брой превози
            lines.add("Total transports: "
                    + TransportDao.getTotalTransportCount());

            // Обща сума
            lines.add("Total income: "
                    + TransportDao.getTotalIncome().getTotalIncome());

            lines.add("");

            // Превози по шофьор
            lines.add("-- Transport count per driver --");
            TransportDao.getTransportCountByDriver()
                    .forEach(d ->
                            lines.add(
                                    d.getDriverName() + " -> " + d.getTransportCount()
                            )
                    );

            lines.add("");

            // Приход по шофьор
            lines.add("-- Income per driver --");
            TransportDao.getIncomeByDriver()
                    .forEach(d ->
                            lines.add(
                                    d.getDriverName() + " -> " + d.getIncome()
                            )
                    );

            lines.add("");

            // Приход за период
            lines.add("Income for period [" + from + " - " + to + "]: "
                    + TransportDao.getIncomeForPeriod(from, to));

            lines.add("");
            lines.add("===== END OF REPORT =====");

            // Запис във файл
            FileUtil.writeLines(fileName, lines);
        }
    }

//    public static List<String> OverallReport(
//            LocalDate from,
//            LocalDate to
//    ) {
//        List<String> lines = new ArrayList<>();
//
//        lines.add("===== GENERAL TRANSPORT REPORT =====");
//        lines.add("");
//
//        // 1. Общ брой превози
//        Long totalTransports = TransportDao.getTotalTransportCount();
//        lines.add("Total transports: " + totalTransports);
//
//        // 2. Обща сума
//        BigDecimal totalIncome = TransportDao.getTotalIncome().getTotalIncome();
//        lines.add("Total income: " + totalIncome);
//
//        lines.add("");
//
//        // 3. Брой превози по шофьор
//        lines.add("Transports per driver:");
//        for (DriverTransportCountDto dto : TransportDao.getTransportCountByDriver()) {
//            lines.add(String.format(
//                    " - %s (ID %d): %d transports",
//                    dto.getDriverName(),
//                    dto.getDriverId(),
//                    dto.getTransportCount()
//            ));
//        }
//
//        lines.add("");
//
//        // 4. Приходи по шофьор
//        lines.add("Income per driver:");
//        for (DriverIncomeDto dto : TransportDao.getIncomeByDriver()) {
//            lines.add(String.format(
//                    " - %s (ID %d): %s",
//                    dto.getDriverName(),
//                    dto.getDriverId(),
//                    dto.getIncome()
//            ));
//        }
//
//        lines.add("");
//
//        // 5. Приход за период
//        BigDecimal periodIncome =
//                TransportDao.getIncomeForPeriod(from, to);
//
//        lines.add(String.format(
//                "Income for period [%s - %s]: %s",
//                from, to, periodIncome
//        ));
//
//        lines.add("");
//        lines.add("===== END OF REPORT =====");
//
//        return lines;
//
//    }
//
//}