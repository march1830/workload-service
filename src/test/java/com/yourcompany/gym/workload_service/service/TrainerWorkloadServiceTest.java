package com.yourcompany.gym.workload_service.service;

import com.yourcompany.gym.workload_service.dto.TrainerWorkloadRequest;
import com.yourcompany.gym.workload_service.model.TrainerSummary;
import com.yourcompany.gym.workload_service.repository.TrainerWorkloadRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TrainerWorkloadServiceTest {

    @Mock
    private TrainerWorkloadRepository workloadRepository;

    @InjectMocks
    private TrainerWorkloadService workloadService;

    private TrainerWorkloadRequest request;

    @BeforeEach
    void setUp() {
        request = new TrainerWorkloadRequest();
        request.setTrainerUsername("test.trainer");
        request.setTrainerFirstName("Test");
        request.setTrainerLastName("Trainer");
        request.setIsActive(true);
        request.setTrainingDate(LocalDate.of(2025, 1, 15));
        request.setTrainingDuration(100L);
        request.setActionType("ADD");
    }

    @Test
    void processWorkload_ShouldCreateNewRecord_WhenTrainerNotFound() {
        when(workloadRepository.findByTrainerUsername("test.trainer"))
                .thenReturn(Optional.empty());

        workloadService.processWorkload(request);

        verify(workloadRepository, times(1)).save(any(TrainerSummary.class));
    }

    @Test
    void processWorkload_ShouldUpdateExistingRecord_WhenTrainerFound() {
        TrainerSummary existingSummary = new TrainerSummary();
        existingSummary.setTrainerUsername("test.trainer");

        when(workloadRepository.findByTrainerUsername("test.trainer"))
                .thenReturn(Optional.of(existingSummary));

        workloadService.processWorkload(request);

        verify(workloadRepository, times(1)).save(existingSummary);
    }
}
