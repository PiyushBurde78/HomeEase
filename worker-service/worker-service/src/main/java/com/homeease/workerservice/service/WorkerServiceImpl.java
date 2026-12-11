
package com.homeease.workerservice.service;

import com.homeease.workerservice.dto.CreateWorkerRequest;
import com.homeease.workerservice.dto.UpdateWorkerRequest;
import com.homeease.workerservice.dto.WorkerResponse;
import com.homeease.workerservice.entity.Worker;
import com.homeease.workerservice.entity.SkillCategory;
import com.homeease.workerservice.entity.AvailabilityStatus;
import com.homeease.workerservice.entity.VerificationStatus;
import com.homeease.workerservice.exception.ResourceNotFoundException;
import com.homeease.workerservice.exception.DuplicateResourceException;
import com.homeease.workerservice.repository.WorkerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;


@Service
@Transactional
public class WorkerServiceImpl implements WorkerService
{

    private final WorkerRepository workerRepository;

    public WorkerServiceImpl(WorkerRepository workerRepository)
    {
        this.workerRepository = workerRepository;
    }

    // Register new worker
    @Override
    public WorkerResponse registerWorker(CreateWorkerRequest request)
    {

        if (workerRepository.existsByIdentityId(request.identityId()))
        {
            throw new DuplicateResourceException(
                    "Worker already exists for identity ID: "
                            + request.identityId()
            );
        }

        if (workerRepository.existsByEmail(request.email()))
        {
            throw new DuplicateResourceException(
                    "Worker email already exists: " + request.email()
            );
        }

        Worker worker = Worker.builder()
                .identityId(request.identityId())
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .phoneNumber(request.phoneNumber())
                .skillCategory(request.skillCategory())
                .experienceYears(request.experienceYears())
                .city(request.city())
                .serviceRadiusKm(request.serviceRadiusKm())
                .availabilityStatus(AvailabilityStatus.OFFLINE)
                .verificationStatus(VerificationStatus.PENDING)
                .build();

        Worker savedWorker = workerRepository.save(worker);

        return mapToResponse(savedWorker);
    }

    // Get worker by database ID
    @Override
    @Transactional(readOnly = true)
    public WorkerResponse getWorkerById(Long workerId)
    {

        Worker worker = workerRepository.findById(workerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Worker not found with ID: " + workerId
                ));

        return mapToResponse(worker);
    }

    // Get worker by Identity Service ID
    @Override
    @Transactional(readOnly = true)
    public WorkerResponse getWorkerByIdentityId(Long identityId)
    {

        Worker worker = workerRepository.findByIdentityId(identityId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Worker not found with Identity ID: " + identityId
                ));

        return mapToResponse(worker);
    }

    // Get all workers
    @Override
    @Transactional(readOnly = true)
    public List<WorkerResponse> getAllWorkers()
    {

        return workerRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Update worker profile
    @Override
    public WorkerResponse updateWorker(
            Long workerId,
            UpdateWorkerRequest request
    ) {

        Worker worker = workerRepository.findById(workerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Worker not found with ID: " + workerId
                ));

        if (workerRepository.existsByEmailAndIdNot(
                request.email(), workerId))
        {

            throw new DuplicateResourceException(
                    "Email already registered: " + request.email()
            );
        }

        worker.setFirstName(request.firstName());
        worker.setLastName(request.lastName());
        worker.setEmail(request.email());
        worker.setPhoneNumber(request.phoneNumber());
        worker.setSkillCategory(request.skillCategory());
        worker.setExperienceYears(request.experienceYears());
        worker.setCity(request.city());
        worker.setServiceRadiusKm(request.serviceRadiusKm());

        Worker updatedWorker = workerRepository.save(worker);

        return mapToResponse(updatedWorker);
    }

    // Delete worker
    @Override
    public void deleteWorker(Long workerId)
    {

        Worker worker = workerRepository.findById(workerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Worker not found with ID: " + workerId
                ));

        workerRepository.delete(worker);
    }

    // Search workers by city
    @Override
    @Transactional(readOnly = true)
    public List<WorkerResponse> getWorkersByCity(String city)
    {

        return workerRepository.findByCityIgnoreCase(city)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Search workers by skill
    @Override
    @Transactional(readOnly = true)
    public List<WorkerResponse> getWorkersBySkill(
            SkillCategory skillCategory
    ) {

        return workerRepository.findBySkillCategory(skillCategory)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get all available workers
    @Override
    @Transactional(readOnly = true)
    public List<WorkerResponse> getAvailableWorkers()
    {

        return workerRepository
                .findByAvailabilityStatusAndVerificationStatus(
                        AvailabilityStatus.AVAILABLE,
                        VerificationStatus.VERIFIED
                )
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Search verified and available workers by city and skill
    @Override
    @Transactional(readOnly = true)
    public List<WorkerResponse> searchAvailableWorkers(
            String city,
            SkillCategory skillCategory
    ) {

        return workerRepository
                .findByCityIgnoreCaseAndSkillCategoryAndAvailabilityStatusAndVerificationStatus(
                        city,
                        skillCategory,
                        AvailabilityStatus.AVAILABLE,
                        VerificationStatus.VERIFIED
                )
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Convert Entity to Response DTO
    private WorkerResponse mapToResponse(Worker worker)
    {

        return new WorkerResponse(
                worker.getId(),
                worker.getIdentityId(),
                worker.getFirstName(),
                worker.getLastName(),
                worker.getEmail(),
                worker.getPhoneNumber(),
                worker.getSkillCategory(),
                worker.getExperienceYears(),
                worker.getCity(),
                worker.getServiceRadiusKm(),
                worker.getAvailabilityStatus(),
                worker.getVerificationStatus(),
                worker.getCreatedAt(),
                worker.getUpdatedAt()
        );
    }
}
