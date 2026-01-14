package com.warehouse.smartwarehouse.service;

import com.warehouse.smartwarehouse.model.Slot;
import com.warehouse.smartwarehouse.repository.SlotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    @Autowired private SlotRepository slotRepository;

    @Override
    public void run(String... args) {
        if (slotRepository.count() == 0) {
            for (int i = 0; i < 20; i++) {
                String zone = (i < 5) ? "Near Dispatch" : (i >= 15 ? "Deep Storage" : "Standard");
                slotRepository.save(new Slot("S-" + (101 + i), zone));
            }
        }
    }
}