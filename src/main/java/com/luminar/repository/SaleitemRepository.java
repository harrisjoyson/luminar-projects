
package com.luminar.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.luminar.entity.Sale;

@Repository
public interface SaleitemRepository extends JpaRepository<Sale, Integer> {

    // Match customer flowers with flowers table
    @Query(value = """
        SELECT
            f.flower_id AS flowerId,
            f.flower_name AS flowerName,
            c.customer_name AS customerName,
            c.flower_weight AS flowerWeight,
            f.rate AS rate,
            (c.flower_weight * f.rate) AS amount
        FROM flowers f
        INNER JOIN customers c
            ON LOWER(TRIM(f.flower_name)) =
               LOWER(TRIM(c.flower_name))
        """, nativeQuery = true)
    List<SaleitemViewRepository> getSaleDetails();

    // Duplicate check using customer name and flower ID
    boolean existsByCustomerNameAndFlowerId(
            String customerName, int flowerId);
}
