package org.example.suppliersserver.service;

import org.example.suppliersserver.dto.RequestFeedbackDto;
import org.example.suppliersserver.dto.ResponseFeedbackDto;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;

public interface FeedbackService {
    Page<ResponseFeedbackDto> getFeedback(long id, Integer offset, Integer limit);
    String createFeedback(RequestFeedbackDto createFeedbackDto, Authentication authentication);
    String editFeedback(long id, RequestFeedbackDto editFeedbackDto, Authentication authentication);
    String deleteFeedback(long id, Authentication authentication);
}
