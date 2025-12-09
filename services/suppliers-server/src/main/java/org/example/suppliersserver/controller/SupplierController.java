package org.example.suppliersserver.controller;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.example.suppliersserver.dto.RequestSupplierDto;
import org.example.suppliersserver.dto.ResponseSupplierDto;
import org.example.suppliersserver.dto.ResponseSuppliersAllDto;
import org.example.suppliersserver.service.SupplierService;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/supplier")
public class SupplierController {

    private final SupplierService supplierService;

    public SupplierController(SupplierService supplierService) {
        this.supplierService = supplierService;
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping()
    public Page<ResponseSuppliersAllDto> getSupplierList(@RequestParam(value = "offset", defaultValue = "0") @Min(0) Integer offset,
                                                         @RequestParam(value = "limit", defaultValue = "20") @Min(1) @Max(100) Integer limit) {
        return supplierService.getSupplierList(offset, limit);
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/{id}")
    public ResponseSupplierDto getSupplier(@PathVariable long id,
                                           @RequestParam(value = "offset", defaultValue = "0") @Min(0) Integer offset,
                                           @RequestParam(value = "limit", defaultValue = "20") @Min(1) @Max(100) Integer limit) {
        return supplierService.getSupplier(id, offset, limit);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping()
    public String createSupplier(@RequestBody RequestSupplierDto createSupplierDto) {
        return supplierService.createSupplier(createSupplierDto);
    }

    @ResponseStatus(HttpStatus.OK)
    @PatchMapping("/{id}")
    public String editSupplier(@PathVariable long id,
                               @RequestBody RequestSupplierDto createSupplierDto){
        return supplierService.editSupplier(id, createSupplierDto);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public String deleteSupplier(@PathVariable long id) {
        return supplierService.deleteSupplier(id);
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/test")
    public String test(){
        return "test";
    }
    
}
