package com.homeease.userservice.repository;

import com.homeease.userservice.entity.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;




@Repository
public interface UserProfileRepository extends JpaRepository<UserProfile,Long>
{

    Optional<UserProfile> findByIdentityId(Long identityId);

    boolean existsByIdentityId(Long identityId);

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, Long id);

}
