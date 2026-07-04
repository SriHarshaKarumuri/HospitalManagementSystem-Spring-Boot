package com.virtusa.hms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.virtusa.hms.entity.Receiptionist;

public interface ReceiptionRepository extends JpaRepository<Receiptionist, Integer> {

	Receiptionist findByRecname(String username);
}
