package com.santifcb0912.markertplace.supermarket.repository;

import com.santifcb0912.markertplace.supermarket.model.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ISaleRepository extends JpaRepository<Sale,Long> {

    // Buscar ventas no borradas
    List<Sale> findByActiveTrue();

    //Buscar venta activa por id
    Optional<Sale> findBySaleIdAndActiveTrue(Long saleId);

    //buscar sucursal y estado activo
    List<Sale> findByBranchBranchIdAndActiveTrue(Long branchId);

    //Buscar ventas inactivas
    List <Sale> findByActiveFalse();


    //Buscar por sucursal y rango de fechas
    @Query("SELECT s From Sale s WHERE s.branch.branchId = :branchId " +
            " AND s.saleDate BETWEEN :startDate AND :endDate AND s.active = true")
    List<Sale>findByBranchAndDateRange(@Param("branchId")Long branchId,
                                       @Param("startDate") LocalDateTime start,
                                       @Param("endDate") LocalDateTime end);
//findByBranchBranchIdAndSaleDateBetweenAndActiveTrue
}
/*SELECT * FROM sale s
INNER JOIN branch b ON s.branch_branch_id = b.branch_id  -- Hibernate genera esto
WHERE b.branch_id = ?
AND s.sale_date BETWEEN '2024-12-08 00:00:00' AND '2024-12-09 00:00:00'
AND s.active = true;*/
