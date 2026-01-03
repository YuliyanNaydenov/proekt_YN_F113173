package org.example.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.example.configuration.SessionFactoryUtil;
import org.hibernate.Session;

import java.math.BigDecimal;


public class TotalIncomeDto {

    private BigDecimal totalIncome;

    public TotalIncomeDto(BigDecimal totalIncome) {
        this.totalIncome = totalIncome;
    }

    public BigDecimal getTotalIncome() {
        return totalIncome;
    }
}
//@AllArgsConstructor
//@Getter
//@Setter
//@ToString
//public class TotalIncomeDto {
//
//    private Double totalIncome;
//
//    public static TotalIncomeDto getTotalIncome() {
//        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
//            return session.createQuery(
//                            "SELECT new org.example.dto.TotalIncomeDto(" +
//                                    "SUM(t.price)) " +
//                                    "FROM Transport t",
//                            TotalIncomeDto.class
//                    )
//                    .getSingleResult();
//        }
//    }
//}
