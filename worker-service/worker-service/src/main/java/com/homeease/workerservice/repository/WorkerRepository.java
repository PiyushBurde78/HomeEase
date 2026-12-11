
package com.homeease.workerservice.repository;

import com.homeease.workerservice.entity.AvailabilityStatus;
import com.homeease.workerservice.entity.SkillCategory;
import com.homeease.workerservice.entity.VerificationStatus;
import com.homeease.workerservice.entity.Worker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;




@Repository
public interface WorkerRepository extends JpaRepository<Worker, Long>
{

    // Find worker using Identity Service ID

    Optional<Worker> findByIdentityId(Long identityId);

    // Find worker using email

    Optional<Worker> findByEmail(String email);

    // Check whether identity ID already exists

    boolean existsByIdentityId(Long identityId);

    // Check whether email already exists

    boolean existsByEmail(String email);

    // Check duplicate email excluding current worker

    boolean existsByEmailAndIdNot(String email, Long id);

    // Find workers by city
    List<Worker> findByCityIgnoreCase(String city);

    // Find workers by skill category

    List<Worker> findBySkillCategory(SkillCategory skillCategory);

    // Find workers by availability
    List<Worker> findByAvailabilityStatus(
            AvailabilityStatus availabilityStatus
    );

    // Find workers by verification status
    List<Worker> findByVerificationStatus(
            VerificationStatus verificationStatus
    );

    // Find available and verified workers
    List<Worker> findByAvailabilityStatusAndVerificationStatus(
            AvailabilityStatus availabilityStatus,
            VerificationStatus verificationStatus
    );

    // Find available and verified workers by city and skill
    List<Worker> findByCityIgnoreCaseAndSkillCategoryAndAvailabilityStatusAndVerificationStatus(
            String city,
            SkillCategory skillCategory,
            AvailabilityStatus availabilityStatus,
            VerificationStatus verificationStatus
    );
}
