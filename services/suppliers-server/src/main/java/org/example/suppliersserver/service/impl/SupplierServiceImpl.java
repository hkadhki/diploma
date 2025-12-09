package org.example.suppliersserver.service.impl;

import org.example.suppliersserver.dto.RequestSupplierDto;
import org.example.suppliersserver.dto.ResponseSupplierDto;
import org.example.suppliersserver.dto.ResponseSuppliersAllDto;
import org.example.suppliersserver.exceptions.ErrorInputDataException;
import org.example.suppliersserver.mapper.SupplierMapper;
import org.example.suppliersserver.model.RegionEntity;
import org.example.suppliersserver.model.SupplierEntity;
import org.example.suppliersserver.repository.FeedbackRepository;
import org.example.suppliersserver.repository.RegionRepository;
import org.example.suppliersserver.repository.SupplierRepository;
import org.example.suppliersserver.service.SupplierService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SupplierServiceImpl implements SupplierService {

    private final SupplierRepository supplierRepository;
    private final SupplierMapper supplierMapper;
    private final RegionRepository regionRepository;
    private final FeedbackRepository feedbackRepository;

    public SupplierServiceImpl(SupplierRepository supplierRepository, SupplierMapper supplierMapper, RegionRepository regionRepository, FeedbackRepository feedbackRepository) {
        this.supplierRepository = supplierRepository;
        this.supplierMapper = supplierMapper;
        this.regionRepository = regionRepository;
        this.feedbackRepository = feedbackRepository;
    }

    @Override
    public ResponseSupplierDto getSupplier(long id, Integer offset, Integer limit) {
        SupplierEntity supplierEntity = supplierRepository.findById(id).orElseThrow(() -> new ErrorInputDataException("Supplier not found"));
        ResponseSupplierDto responseSupplierDto = supplierMapper.toDto(supplierEntity);
        System.out.println(feedbackRepository.findBySupplierId(id, PageRequest.of(offset, limit)).getContent().toString());
        responseSupplierDto.setFeedbacks(feedbackRepository.findBySupplierId(id, PageRequest.of(offset, limit)));
        return responseSupplierDto;
    }

    @Override
    public Page<ResponseSuppliersAllDto> getSupplierList(Integer offset, Integer limit) {
        return supplierRepository.findAllSuppliersWithRegion(PageRequest.of(offset, limit));
    }

    @Override
    public String createSupplier(RequestSupplierDto createSupplierDto) {
        if (!supplierRepository.existsByName(createSupplierDto.getName())){
            SupplierEntity supplierEntity = supplierMapper.toEntity(createSupplierDto);
            RegionEntity regionEntity = regionRepository.findByName(createSupplierDto.getRegions()).orElseThrow(() -> new ErrorInputDataException("Region not found"));
            supplierEntity.setRegion(regionEntity);
            supplierRepository.save(supplierEntity);
            return "Create Supplier Success";
        }
        throw new ErrorInputDataException("Supplier already exists");
    }

    @Override
    public String editSupplier(long id, RequestSupplierDto editSupplierDto) {
        Optional<SupplierEntity> supplierEntityOptional = supplierRepository.findById(id);
        if (supplierEntityOptional.isPresent()){
            SupplierEntity supplierEntity = supplierEntityOptional.get();
            if(editSupplierDto.getName() != null){
                supplierEntity.setName(editSupplierDto.getName());
            }
            if(editSupplierDto.getDescription() != null){
                supplierEntity.setDescription(editSupplierDto.getDescription());
            }
            if(editSupplierDto.getRegions() != null){
                RegionEntity region = regionRepository.findByName(editSupplierDto.getRegions()).orElseThrow(() -> new ErrorInputDataException("Region not found"));
                supplierEntity.setRegion(region);
            }
            supplierRepository.save(supplierEntity);
            return "Edit supplier successfully";
        }
        throw new ErrorInputDataException("Supplier not found");
    }

    @Override
    public String deleteSupplier(long id) {
        if (supplierRepository.existsById(id)){
            supplierRepository.deleteById(id);
            return "Delete supplier successfully";
        }
        throw new ErrorInputDataException("Supplier not found");
    }
}
