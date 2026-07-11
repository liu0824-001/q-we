package com.example.redisdemo.config;

import com.example.redisdemo.entity.Resident;
import com.example.redisdemo.repository.ResidentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ResidentRepository residentRepository;

    public DataInitializer(ResidentRepository residentRepository) {
        this.residentRepository = residentRepository;
    }

    @Override
    public void run(String... args) {
        if (residentRepository.count() == 0) {
            residentRepository.save(new Resident("张三", 35, "男", "13800138001", "北京市海淀区中关村大街1号"));
            residentRepository.save(new Resident("李四", 28, "女", "13800138002", "上海市浦东新区张江路100号"));
            residentRepository.save(new Resident("王五", 42, "男", "13800138003", "广州市天河区天河路200号"));
            System.out.println(">>> 初始数据已插入");
        }
    }
}
