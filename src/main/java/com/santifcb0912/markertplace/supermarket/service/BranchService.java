package com.santifcb0912.markertplace.supermarket.service;

import com.santifcb0912.markertplace.supermarket.dto.BranchDTO;
import com.santifcb0912.markertplace.supermarket.exception.NotFoundException;
import com.santifcb0912.markertplace.supermarket.mapper.Mapper;
import com.santifcb0912.markertplace.supermarket.model.Branch;
import com.santifcb0912.markertplace.supermarket.repository.IBranchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BranchService implements IBranchService {

    private IBranchRepository branchRepo;

    //Dependecy Injection by Constructor
    @Autowired
    public BranchService(IBranchRepository branchRepo) {
        this.branchRepo = branchRepo;
    }

    //-------------------ALTA--------------------
    @Override
    public BranchDTO saveBranch(BranchDTO branchDto) {
        Branch bra = Branch.builder()
                .name(branchDto.getName())
                .location(branchDto.getLocation())
                .manager(branchDto.getManager())
                .openingHours(branchDto.getOpeningHours())
                .phoneNumber(branchDto.getPhoneNumber())
                .build();
        return Mapper.toDTO(branchRepo.save(bra));
    }

    //---------------------LECTURA---------------------
    @Override
    public List<BranchDTO> branchList() {
        //List<Sale> → Stream<Sale> → Stream<SaleDTO> → List<SaleDTO>
        return branchRepo.findAll().stream().map(Mapper::toDTO).toList();
    }

    //------------------------BAJA--------------------------
    @Override
    public void deleteBranch(Long id) {
        branchRepo.findById(id).orElseThrow(() -> new NotFoundException("No found sale to delete"));
        branchRepo.deleteById(id);
    }

    //----------------------MODIFICACION--------------------
    @Override
    public BranchDTO updateBranch(Long id, BranchDTO branchDTO) {
        Branch bra = branchRepo.findById(id).orElseThrow(() -> new NotFoundException("No found Sale"));
        bra.setName(branchDTO.getName());
        bra.setLocation(branchDTO.getLocation());
        bra.setManager(branchDTO.getManager());
        bra.setPhoneNumber(branchDTO.getPhoneNumber());
        bra.setOpeningHours(branchDTO.getOpeningHours());

        //devuelvo objeto actualizado como dto
        Branch updateBranch = branchRepo.save(bra);
        return Mapper.toDTO(updateBranch);
    }


}
