package org.example.suppliersserver.service.impl;

import jakarta.transaction.Transactional;
import org.example.suppliersserver.dto.RequestFeedbackDto;
import org.example.suppliersserver.dto.ResponseFeedbackDto;
import org.example.suppliersserver.exceptions.ErrorInputDataException;
import org.example.suppliersserver.exceptions.UnauthorizedErrorException;
import org.example.suppliersserver.mapper.FeedbackMapper;
import org.example.suppliersserver.model.FeedbackEntity;
import org.example.suppliersserver.model.SupplierEntity;
import org.example.suppliersserver.repository.FeedbackRepository;
import org.example.suppliersserver.repository.SupplierRepository;
import org.example.suppliersserver.service.FeedbackService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class FeedbackServiceImpl implements FeedbackService {
    private final FeedbackRepository feedbackRepository;
    private final SupplierRepository supplierRepository;
    private final FeedbackMapper feedbackMapper;

    public FeedbackServiceImpl(FeedbackRepository feedbackRepository, SupplierRepository supplierRepository, FeedbackMapper feedbackMapper) {
        this.feedbackRepository = feedbackRepository;
        this.supplierRepository = supplierRepository;
        this.feedbackMapper = feedbackMapper;
    }


    @Override
    public Page<ResponseFeedbackDto> getFeedback(long id, Integer offset, Integer limit) {
        if(!supplierRepository.existsById(id)){
            throw new ErrorInputDataException("Supplier not found");
        }

        return feedbackRepository.findBySupplierId(id, PageRequest.of(offset, limit));
    }

    @Transactional
    @Override
    public String createFeedback(RequestFeedbackDto createFeedbackDto, Authentication authentication) {
        SupplierEntity supplierEntity = supplierRepository.findById(createFeedbackDto.getSupplierId()).orElseThrow(() -> new ErrorInputDataException("Supplier not found"));

        FeedbackEntity feedbackEntity = feedbackMapper.toEntity(createFeedbackDto);
        if (authentication instanceof JwtAuthenticationToken jwtAuth) {
            Jwt jwt = jwtAuth.getToken();
            UUID uuid = UUID.fromString(jwt.getSubject());
            if(feedbackRepository.existsByWriterIdAndSupplier(uuid, supplierEntity)) {
                throw new ErrorInputDataException("Feedback already exists");
            }

            String firstName = jwt.getClaimAsString("given_name");
            String lastName = jwt.getClaimAsString("family_name");

            feedbackEntity.setWriterId(uuid);
            feedbackEntity.setWriterName(firstName + " " + lastName);
        }else{
            throw new UnauthorizedErrorException("Unauthorized error");
        }
        feedbackEntity.setSupplier(supplierEntity);
        feedbackRepository.save(feedbackEntity);

        supplierEntity.updateRatingStatistics();
        supplierRepository.saveAndFlush(supplierEntity);
        return "success";
    }

    @Transactional
    @Override
    public String editFeedback(long id, RequestFeedbackDto editFeedbackDto, Authentication authentication) {
        FeedbackEntity feedbackEntity = cheekWriter(id, authentication);

        if(editFeedbackDto.getRating() != null) {
            feedbackEntity.setRating(editFeedbackDto.getRating());
        }
        if(editFeedbackDto.getComment() != null) {
            feedbackEntity.setComment(editFeedbackDto.getComment());
        }

        feedbackRepository.save(feedbackEntity);
        SupplierEntity supplierEntity = feedbackEntity.getSupplier();
        supplierEntity.updateRatingStatistics();
        supplierRepository.saveAndFlush(supplierEntity);
        return "success";
    }

    @Transactional
    @Override
    public String deleteFeedback(long id, Authentication authentication) {
        FeedbackEntity feedbackEntity = cheekWriter(id, authentication);
        SupplierEntity supplierEntity = feedbackEntity.getSupplier();

        feedbackRepository.deleteById(feedbackEntity.getId());

        supplierEntity.updateRatingStatistics();
        supplierRepository.saveAndFlush(supplierEntity);
        return "success";
    }




    private FeedbackEntity cheekWriter(long id, Authentication authentication ) {
        FeedbackEntity feedbackEntity = feedbackRepository.findById(id).orElseThrow(() -> new ErrorInputDataException("Feedback not found"));


        if (authentication instanceof JwtAuthenticationToken jwtAuth) {
            Jwt jwt = jwtAuth.getToken();
            UUID uuid = UUID.fromString(jwt.getSubject());

            if(!uuid.equals(feedbackEntity.getWriterId())) {
                throw new UnauthorizedErrorException("Unauthorized error");
            }
        }

        return feedbackEntity;
    }
}
