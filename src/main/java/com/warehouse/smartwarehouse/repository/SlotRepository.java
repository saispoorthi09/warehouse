package com.warehouse.smartwarehouse.repository;

import com.warehouse.smartwarehouse.model.Slot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SlotRepository extends JpaRepository<Slot, String> {}