package com.santifcb0912.markertplace.supermarket.service;

import com.santifcb0912.markertplace.supermarket.dto.BranchDTO;
import com.santifcb0912.markertplace.supermarket.model.Branch;

import java.util.List;

public interface IBranchService {
    //---------Alta---------
    BranchDTO saveBranch(BranchDTO branchDto);

    //-----------Lectura-----------
    List<BranchDTO> branchList();

    //--------------Baja-----------
    void deleteBranch(Long id);

    //-----------Modificacion---------
    BranchDTO updateBranch(Long id, BranchDTO branchDTO);

}
