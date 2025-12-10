package com.example.livelocationshare.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.livelocationshare.model.ShareSession;

public interface ShareSessionRepository extends JpaRepository<ShareSession, Long> {
    Optional<ShareSession> findByShareId(String shareId);
}
