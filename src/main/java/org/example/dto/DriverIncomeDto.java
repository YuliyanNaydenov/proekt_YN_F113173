package org.example.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.example.configuration.SessionFactoryUtil;
import org.hibernate.Session;

import java.math.BigDecimal;
import java.util.List;


public class DriverIncomeDto {

    private Long driverId;
    private String driverName;
    private BigDecimal income;

    public DriverIncomeDto(Long driverId, String driverName, BigDecimal income) {
        this.driverId = driverId;
        this.driverName = driverName;
        this.income = income;
    }

    public Long getDriverId() {
        return driverId;
    }

    public String getDriverName() {
        return driverName;
    }

    public BigDecimal getIncome() {
        return income;
    }
}
//@AllArgsConstructor
//@Getter
//@Setter
//@ToString
//public class DriverIncomeDto {
//
//    private Long driverId;
//    private String driverName;
//    private Double income;
//
//    public static List<DriverIncomeDto> getDriverIncome() {
//        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
//            return session.createQuery(
//                            "SELECT new org.example.dto.DriverIncomeDto(" +
//                                    "e.id, e.name, SUM(t.price)) " +
//                                    "FROM Transport t " +
//                                    "JOIN t.employee e " +
//                                    "GROUP BY e.id, e.name",
//                            DriverIncomeDto.class
//                    )
//                    .getResultList();
//        }
//    }
//}
