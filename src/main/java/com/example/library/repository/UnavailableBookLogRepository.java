package com.example.library.repository;

import com.example.library.model.UnavailableBookLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UnavailableBookLogRepository extends JpaRepository<UnavailableBookLog, Long> {
}
