package org.example.dto;
import lombok.*;
import org.example.configuration.SessionFactoryUtil;
import org.hibernate.Session;

import java.math.BigDecimal;
import java.util.List;


public class CompanyIncomeDto {

    private Long companyId;
    private String companyName;
    private BigDecimal income;

    public CompanyIncomeDto(Long companyId, String companyName, BigDecimal income) {
        this.companyId = companyId;
        this.companyName = companyName;
        this.income = income;
    }

    public Long getCompanyId() {
        return companyId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public BigDecimal getIncome() {
        return income;
    }
}
//@AllArgsConstructor
//@Getter
//@Setter
//@ToString
//public class CompanyIncomeDto {
//
//    private long companyId;
//    private String companyName;
//    private Double income;
//
//    public static List<CompanyIncomeDto> getCompaniesOrderByIncome() {
//        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
//            return session.createQuery(
//                    "SELECT new org.example.dto.CompanyIncomeDto(" +
//                            "c.id, c.name, SUM(t.price)) " +
//                            "FROM Transport t " +
//                            "JOIN t.vehicle v " +
//                            "JOIN v.company c " +
//                            "GROUP BY c.id, c.name " +
//                            "ORDER BY SUM(t.price) DESC",
//                    CompanyIncomeDto.class
//            ).getResultList();
//        }
//    }
//
//}
