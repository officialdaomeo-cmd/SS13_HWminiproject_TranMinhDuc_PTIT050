package com.technova.shop.repository;

import com.technova.shop.entity.Order;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    
    // Xử lý N+1 Query khi load Order kèm OrderItems
    @EntityGraph(attributePaths = {"orderItems"})
    List<Order> findByUserId(Long userId);
}
