package com.luminar.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.luminar.entity.SalesReportEntity;

@Repository
public interface SaleReportRepository
        extends JpaRepository<SalesReportEntity, Integer> {

    @Modifying
    @Transactional
    @Query(value = """
        INSERT INTO sales
        (sale_id, customer_id, `date`, payment_mode,
         customer_name, flower_id, flower_name,
         flower_weight, rate, amount)

        SELECT
            si.sale_id,
            c.customer_id,
            c.`date`,
            c.payment_mode,
            c.customer_name,
            f.flower_id,
            f.flower_name,
            c.flower_weight,
            f.rate,
            si.amount

        FROM sale_items si

        INNER JOIN flowers f
            ON f.flower_id = si.flower_id

        INNER JOIN customers c
            ON LOWER(TRIM(c.flower_name)) =
               LOWER(TRIM(f.flower_name))

        WHERE NOT EXISTS (
            SELECT 1
            FROM sales s
            WHERE s.sale_id = si.sale_id
              AND s.customer_id = c.customer_id
              AND s.flower_id = f.flower_id
        )
        """, nativeQuery = true)
    int syncSalesReport();

    List<SalesReportEntity> findAllByOrderByBillNoDesc();
}