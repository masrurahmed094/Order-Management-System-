package com.yourproject.ordermanagement.repository;

import com.yourproject.ordermanagement.model.PrimaryOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrimaryOrderRepository extends JpaRepository<PrimaryOrder, Long> {
}