package org.example.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

public class DriverTransportCountDto {

    private Long driverId;
    private String driverName;
    private Long transportCount;

    public DriverTransportCountDto(Long driverId, String driverName, Long transportCount) {
        this.driverId = driverId;
        this.driverName = driverName;
        this.transportCount = transportCount;
    }

    public Long getDriverId() {
        return driverId;
    }

    public String getDriverName() {
        return driverName;
    }

    public Long getTransportCount() {
        return transportCount;
    }
}
//@AllArgsConstructor
//@Getter
//@Setter
//@ToString
//public class DriverTransportCountDto {
//
//    private long driverId;
//    private String driverName;
//    private long transportCount;
//}
