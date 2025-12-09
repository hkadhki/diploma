package org.example.suppliersserver.controller;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.example.suppliersserver.dto.RequestFeedbackDto;
import org.example.suppliersserver.dto.ResponseFeedbackDto;
import org.example.suppliersserver.service.FeedbackService;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {

    private final FeedbackService supplierService;

    public FeedbackController(FeedbackService supplierService) {
        this.supplierService = supplierService;
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/supplier/{id}")
    public Page<ResponseFeedbackDto> getFeedback(@PathVariable long id,
                                                @RequestParam(value = "offset", defaultValue = "0") @Min(0) Integer offset,
                                                @RequestParam(value = "limit", defaultValue = "20") @Min(1) @Max(100) Integer limit) {
        return supplierService.getFeedback(id, offset, limit);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/")
    public String createFeedback(@RequestBody RequestFeedbackDto createFeedbackDto,
                                 Authentication authentication) {
        return supplierService.createFeedback(createFeedbackDto, authentication);
    }

    @ResponseStatus(HttpStatus.OK)
    @PatchMapping("/{id}")
    public String editFeedback(@PathVariable long id,
                               @RequestBody RequestFeedbackDto createFeedbackDto,
                               Authentication authentication){
        return supplierService.editFeedback(id, createFeedbackDto, authentication);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public String deleteFeedback(@PathVariable long id,
                                 Authentication authentication) {
        return supplierService.deleteFeedback(id, authentication);
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/test")
    public String test(){
        return "test";
    }
}
