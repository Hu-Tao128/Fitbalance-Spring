package com.fitbalance.develop.Repositories;

import com.fitbalance.develop.Models.PasswordResetToken;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface PasswordResetTokenRepository extends MongoRepository<PasswordResetToken, String> {
    Optional<PasswordResetToken> findByToken(String token);
    Optional<PasswordResetToken> findByPatientIdAndExpiresAtAfter(String patientId, LocalDateTime now);
    void deleteByExpiresAtBefore(LocalDateTime now);
}