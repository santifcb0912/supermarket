package com.santifcb0912.markertplace.supermarket.controller;

import com.santifcb0912.markertplace.supermarket.dto.BranchDTO;
import com.santifcb0912.markertplace.supermarket.model.Branch;
import com.santifcb0912.markertplace.supermarket.service.IBranchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/branch")
public class BranchController {

    private final IBranchService branchServ;

    @Autowired //dependecy injection by consrtructor
    public BranchController(IBranchService branchServi) {
        this.branchServ = branchServi;
    }

    //Alta
    @PostMapping
    public ResponseEntity<BranchDTO> saveBranch(@RequestBody BranchDTO branchDto) {
        BranchDTO created = branchServ.saveBranch(branchDto);
        //retorna toda la solicitud http: el estatus code/el header(URI)/y el cuerpo de la solicitud(id+objeto)
        return ResponseEntity.created(URI.create("/api/branch"
                + created.getBranchId())).body(created);
    }

    //Lectura
    @GetMapping
    public ResponseEntity<List<BranchDTO>> branchList() {
        return ResponseEntity.ok(branchServ.branchList());
    }

    //Baja
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBranch(@PathVariable Long id) {
        branchServ.deleteBranch(id);
        return ResponseEntity.noContent().build();
    }

    //Edicion
    @PutMapping("/{id}")
    public ResponseEntity<BranchDTO> updateBranch(@PathVariable Long id, @RequestBody BranchDTO branchDto) {
        return ResponseEntity.ok(branchServ.updateBranch(id, branchDto));
    }
}
