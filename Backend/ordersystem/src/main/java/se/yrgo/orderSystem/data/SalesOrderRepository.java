package se.yrgo.orderSystem.data;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import se.yrgo.orderSystem.domain.OrderStatus;
import se.yrgo.orderSystem.domain.SalesOrder;

import java.time.LocalDate;
import java.util.List;

public interface SalesOrderRepository extends JpaRepository<SalesOrder, Long> {
    List<SalesOrder> findByCustomerId(Long id);

    List<SalesOrder> findByOrderDate(LocalDate date);

    @Modifying(
            clearAutomatically = true,
            flushAutomatically = true
    )
    @Transactional
    @Query("UPDATE SalesOrder s SET s.status = :status WHERE s.id = :id")
    int updateOrderStatus(@Param("status") OrderStatus status, @Param("id") Long id);
}
