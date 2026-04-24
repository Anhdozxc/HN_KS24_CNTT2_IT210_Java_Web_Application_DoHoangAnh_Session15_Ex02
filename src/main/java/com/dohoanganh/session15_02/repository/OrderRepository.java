package com.dohoanganh.session15_02.repository;

import com.dohoanganh.session15_02.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // @Modifying bắt buộc cho câu lệnh UPDATE/DELETE trong Spring Data JPA
    @Modifying(clearAutomatically = true, flushAutomatically = true)
    // @Transactional để đảm bảo câu UPDATE được commit xuống database
    @Transactional
    @Query("UPDATE Order o SET o.status = 'CANCELLED' WHERE o.id = :orderId")
    int cancelFraudulentOrder(@Param("orderId") Long orderId);
}
