package com.example.it210session01.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SystemConfig {

    @Value("Cyber Center Branch - Hà Nội")
    private String branchName;

    @Value("08:00 AM - 11:00 PM")
    private String openingHour;

    public SystemConfig() {
        System.out.println("SystemConfig Bean được khởi tạo bằng Annotation");
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public String getOpeningHour() {
        return openingHour;
    }

    public void setOpeningHour(String openingHour) {
        this.openingHour = openingHour;
    }

    @Override
    public String toString() {
        return "SystemConfig{" +
                "branchName='" + branchName + '\'' +
                ", openingHour='" + openingHour + '\'' +
                '}';
    }
}
