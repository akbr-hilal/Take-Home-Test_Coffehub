/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.hilal.coffehub.order.repo;

import com.hilal.coffehub.order.domain.Order;
import java.util.List;
import java.util.Map;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author hilal
 */
public interface AnalyticsRepository extends JpaRepository<Order, java.util.UUID> {

    @Query(value = """
        SELECT EXTRACT(MONTH FROM o.order_date)::int AS month,
        SUM(o.total_cents) AS revenue_cents,
        SUM(SUM(o.total_cents)) OVER (ORDER BY EXTRACT(MONTH FROM o.order_date)) AS running_revenue_cents
        FROM orders.orders o
        WHERE EXTRACT(YEAR FROM o.order_date) = :year
        GROUP BY EXTRACT(MONTH FROM o.order_date)
        ORDER BY 1
        """, nativeQuery = true)
    List<Map<String, Object>> revenueMonthly(@Param("year") int year);

    @Query(value = """
        WITH sales AS (
        SELECT date_trunc('month', o.order_date) AS mth, i.product_id, SUM(i.qty) AS qty
        FROM orders.orders o
        JOIN orders.order_item i ON i.order_id = o.id
        GROUP BY 1, i.product_id
        ),
        ranked AS (
        SELECT mth, product_id, qty,
        DENSE_RANK() OVER (PARTITION BY mth ORDER BY qty DESC) AS rnk
        FROM sales
        )
        SELECT to_char(mth,'YYYY-MM') AS month, p.name AS product_name, r.qty
        FROM ranked r
        JOIN catalog.product p ON p.id = r.product_id
        WHERE to_char(mth,'YYYY-MM') = :month AND r.rnk <= :limit
        ORDER BY r.qty DESC
        """, nativeQuery = true)
    List<Map<String, Object>> topProducts(@Param("month") String month, @Param("limit") int limit);
}
