package com.carrello.product.repsitory;

import com.carrello.product.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer> {
    @Query("select p from Product p where p.id in :productIds order by id asc")
    List<Product> findAllIdInWithOrder(@Param("productIds") List<Integer> productIds);
}
