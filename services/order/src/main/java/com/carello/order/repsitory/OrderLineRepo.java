package com.carello.order.repsitory;

import com.carello.order.entity.OrderLine;
import com.carello.order.record.OrderLineResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderLineRepo extends JpaRepository<OrderLine, Integer> {
    @Query("SELECT o FROM OrderLine o WHERE o.order.id = :orderId")
    public List<OrderLine> findAllByOrderId(@Param("orderId") Integer orderId);
}
