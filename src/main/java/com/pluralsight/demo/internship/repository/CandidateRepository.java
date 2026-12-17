package com.pluralsight.demo.internship.repository;

import com.pluralsight.demo.internship.model.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CandidateRepository extends JpaRepository<Candidate, Long> {
    List<Candidate> findByFieldOfStudy(String fieldOfStudy);

    @Modifying
    @Transactional
    @Query("UPDATE Candidate c SET c.registeredAt = :registeredAt WHERE c.registeredAt IS NULL")
    int backfillRegisteredAt(@Param("registeredAt") LocalDateTime registeredAt);
}
