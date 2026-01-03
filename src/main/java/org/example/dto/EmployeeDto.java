package org.example.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.example.entity.Qualification;

import javax.swing.text.Position;


public class EmployeeDto {

    private Long id;
    private String name;
    private Qualification qualification;

    public EmployeeDto(Long id, String name, Qualification qualification) {
        this.id = id;
        this.name = name;
        this.qualification = qualification;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Qualification getQualification() {
        return qualification;
    }
}
//@AllArgsConstructor
//@Getter
//@Setter
//@ToString
//public class EmployeeDto {
//
//    private long id;
//    private String name;
//    private Qualification qualification;
//}

