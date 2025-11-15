package com.hybrid.model.testautomationpractice;

import lombok.Data;

import java.io.Serializable;

@Data
public class CpuInformationDto implements Serializable {

    private String name;
    private double diskSpeedMbPerSec;
    private double networkSpeedInMbps;
    private double MemoryInMb;
    private double CpuPercent;

    @Override
    public String toString() {
        return "<tr>" +
                "<td>" + getName() + "</td>" +
                "<td>" + getDiskSpeedMbPerSec() + "</td>" +
                "<td>" + getNetworkSpeedInMbps() + "</td>" +
                "<td>" + getMemoryInMb() + "</td>" +
                "<td>" + getCpuPercent() + "</td>" +
                "</tr>";
    }
}
