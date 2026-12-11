package com.homeease.workerservice.service;

import com.homeease.workerservice.dto.CreateWorkerRequest;
import com.homeease.workerservice.dto.UpdateWorkerRequest;
import com.homeease.workerservice.dto.WorkerResponse;
import com.homeease.workerservice.entity.SkillCategory;
import java.util.List;



public interface WorkerService
{
    WorkerResponse registerWorker(CreateWorkerRequest request);

    WorkerResponse getWorkerById(Long workerId);

    WorkerResponse getWorkerByIdentityId(Long identityId);

    List<WorkerResponse> getAllWorkers();

    WorkerResponse updateWorker(
            Long workerId,
            UpdateWorkerRequest request
    );

    void deleteWorker(Long workerId);

    List<WorkerResponse> getWorkersByCity(String city);

    List<WorkerResponse> getWorkersBySkill(SkillCategory skillCategory);

    List<WorkerResponse> getAvailableWorkers();

    List<WorkerResponse> searchAvailableWorkers(
            String city,
            SkillCategory skillCategory
    );

}
