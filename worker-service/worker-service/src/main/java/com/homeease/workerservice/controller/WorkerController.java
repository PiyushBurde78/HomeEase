package com.homeease.workerservice.controller;

import com.homeease.workerservice.dto.CreateWorkerRequest;
import com.homeease.workerservice.dto.UpdateWorkerRequest;
import com.homeease.workerservice.dto.WorkerResponse;
import com.homeease.workerservice.entity.SkillCategory;
import com.homeease.workerservice.service.WorkerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;



@RestController
@RequestMapping("/api/workers")
public class WorkerController
{

    private final WorkerService workerService;

    public WorkerController(WorkerService workerService) {
        this.workerService = workerService;
    }

    // 1. Register new worker
    @PostMapping
    public ResponseEntity<WorkerResponse> registerWorker(
            @Valid @RequestBody CreateWorkerRequest request) {

        WorkerResponse response = workerService.registerWorker(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // 2. Get worker by ID
    @GetMapping("/{workerId}")
    public ResponseEntity<WorkerResponse> getWorkerById(
            @PathVariable Long workerId) {

        return ResponseEntity.ok(
                workerService.getWorkerById(workerId)
        );
    }

    // 3. Get all workers
    @GetMapping
    public ResponseEntity<List<WorkerResponse>> getAllWorkers() {

        return ResponseEntity.ok(
                workerService.getAllWorkers()
        );
    }

    // 4. Get worker by Identity ID
    @GetMapping("/identity/{identityId}")
    public ResponseEntity<WorkerResponse> getWorkerByIdentityId(
            @PathVariable Long identityId) {

        return ResponseEntity.ok(
                workerService.getWorkerByIdentityId(identityId)
        );
    }

    // 5. Update worker
    @PutMapping("/{workerId}")
    public ResponseEntity<WorkerResponse> updateWorker(
            @PathVariable Long workerId,
            @Valid @RequestBody UpdateWorkerRequest request) {

        return ResponseEntity.ok(
                workerService.updateWorker(workerId, request)
        );
    }

    // 6. Delete worker
    @DeleteMapping("/{workerId}")
    public ResponseEntity<Void> deleteWorker(
            @PathVariable Long workerId) {

        workerService.deleteWorker(workerId);

        return ResponseEntity.noContent().build();
    }

    // 7. Search workers by city
    @GetMapping("/search/city/{city}")
    public ResponseEntity<List<WorkerResponse>> getWorkersByCity(
            @PathVariable String city) {

        return ResponseEntity.ok(
                workerService.getWorkersByCity(city)
        );
    }

    // 8. Search workers by skill category
    @GetMapping("/search/skill/{skillCategory}")
    public ResponseEntity<List<WorkerResponse>> getWorkersBySkill(
            @PathVariable SkillCategory skillCategory) {

        return ResponseEntity.ok(
                workerService.getWorkersBySkill(skillCategory)
        );
    }

    // 9. Get available and verified workers
    @GetMapping("/available")
    public ResponseEntity<List<WorkerResponse>> getAvailableWorkers() {

        return ResponseEntity.ok(
                workerService.getAvailableWorkers()
        );
    }

    // 10. Search available workers by city and skill
    @GetMapping("/search")
    public ResponseEntity<List<WorkerResponse>> searchAvailableWorkers(
            @RequestParam String city,
            @RequestParam SkillCategory skillCategory) {

        return ResponseEntity.ok(
                workerService.searchAvailableWorkers(city, skillCategory)
        );
    }
}
