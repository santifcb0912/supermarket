package com.santifcb0912.markertplace.supermarket.repository;

import com.santifcb0912.markertplace.supermarket.model.Branch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IBranchRepository extends JpaRepository <Branch, Long> {
}
