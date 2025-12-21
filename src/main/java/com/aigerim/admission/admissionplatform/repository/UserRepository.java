// src/main/java/com/aigerim/admission/admissionplatform/repository/UserRepository.java
package com.aigerim.admission.admissionplatform.repository;

import com.aigerim.admission.admissionplatform.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
