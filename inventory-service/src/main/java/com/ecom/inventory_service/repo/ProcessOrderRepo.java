package com.ecom.inventory_service.repo;

import com.ecom.inventory_service.entity.ProcessOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProcessOrderRepo extends JpaRepository<ProcessOrder,Long> {

    boolean existsByOrderId(String orderId);

}


