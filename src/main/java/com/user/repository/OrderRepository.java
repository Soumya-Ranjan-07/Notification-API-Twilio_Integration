package com.user.repository;

import com.user.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {

    // find orders scheduled for delivery on a particular day
    List<Order> findByDeliveryDateBetween(LocalDateTime startOfDay, LocalDateTime endOfDay);
}
