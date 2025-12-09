package org.example.suppliersserver.service;

import org.example.suppliersserver.dto.RequestSupplierDto;
import org.example.suppliersserver.dto.ResponseSupplierDto;
import org.example.suppliersserver.dto.ResponseSuppliersAllDto;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;

import java.util.List;

public interface SupplierService {
    ResponseSupplierDto getSupplier(long id, Integer offset, Integer limit);
    Page<ResponseSuppliersAllDto> getSupplierList(Integer offset, Integer limit);
    String createSupplier(RequestSupplierDto createSupplierDto);
    String editSupplier(long id, RequestSupplierDto editSupplierDto);
    String deleteSupplier(long id);
}
