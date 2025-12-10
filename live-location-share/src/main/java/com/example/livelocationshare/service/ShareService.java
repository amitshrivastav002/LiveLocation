package com.example.livelocationshare.service;

import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.example.livelocationshare.dto.CurrentLocationResponse;
import com.example.livelocationshare.dto.LocationUpdateRequest;
import com.example.livelocationshare.model.ShareSession;
import com.example.livelocationshare.repository.ShareSessionRepository;

@Service
public class ShareService {

    private final ShareSessionRepository repository;

    @Value("${app.viewer-base-url:http://localhost:8080/viewer.html}")
    private String viewerBaseUrl;

    private final SecureRandom random = new SecureRandom();

    public ShareService(ShareSessionRepository repository) {
        this.repository = repository;
    }

    // generate random URL-safe token
    private String generateShareId() {
        byte[] bytes = new byte[12]; // 16 chars approx
        random.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    public ShareSession startSession() {
        ShareSession session = new ShareSession();
        session.setShareId(generateShareId());
        session.setActive(true);
        return repository.save(session);
    }

    public void updateLocation(String shareId, LocationUpdateRequest req) {
        ShareSession session = repository.findByShareId(shareId)
                .orElseThrow(() -> new RuntimeException("Session not found"));

        if (!session.isActive()) {
            throw new RuntimeException("Session inactive");
        }

        session.setLastLatitude(req.getLatitude());
        session.setLastLongitude(req.getLongitude());
        session.setLastAccuracyM(req.getAccuracyM());
        session.setLastUpdatedAt(Instant.now());

        repository.save(session);
    }

    public CurrentLocationResponse getCurrentLocation(String shareId) {
        ShareSession session = repository.findByShareId(shareId)
                .orElseThrow(() -> new RuntimeException("Session not found"));

        if (session.getLastLatitude() == null || session.getLastLongitude() == null) {
            throw new RuntimeException("No location yet");
        }

        return new CurrentLocationResponse(
                session.getLastLatitude(),
                session.getLastLongitude(),
                session.getLastAccuracyM(),
                session.getLastUpdatedAt(),
                session.isActive()
        );
    }

    public void stopSession(String shareId) {
        ShareSession session = repository.findByShareId(shareId)
                .orElseThrow(() -> new RuntimeException("Session not found"));
        session.setActive(false);
        repository.save(session);
    }

    public String buildViewerUrl(String shareId) {
        return viewerBaseUrl + "?shareId=" + shareId;
    }
}
