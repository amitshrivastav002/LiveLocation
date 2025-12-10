package com.example.livelocationshare.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.livelocationshare.dto.CurrentLocationResponse;
import com.example.livelocationshare.dto.LocationUpdateRequest;
import com.example.livelocationshare.dto.StartShareResponse;
import com.example.livelocationshare.model.ShareSession;
import com.example.livelocationshare.service.ShareService;

@RestController
@RequestMapping("/api/share")
@CrossOrigin(origins = "*") // for dev; restrict in prod
public class ShareController {

    private final ShareService shareService;

    public ShareController(ShareService shareService) {
        this.shareService = shareService;
    }

    @PostMapping("/start")
    public ResponseEntity<StartShareResponse> start() {
        ShareSession session = shareService.startSession();
        String url = shareService.buildViewerUrl(session.getShareId());
        return ResponseEntity.ok(new StartShareResponse(session.getShareId(), url));
    }

    @PostMapping("/{shareId}/location")
    public ResponseEntity<Void> updateLocation(@PathVariable String shareId,
                                               @RequestBody LocationUpdateRequest request) {
        shareService.updateLocation(shareId, request);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{shareId}")
    public ResponseEntity<CurrentLocationResponse> getLocation(@PathVariable String shareId) {
        CurrentLocationResponse response = shareService.getCurrentLocation(shareId);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{shareId}/stop")
    public ResponseEntity<Void> stop(@PathVariable String shareId) {
        shareService.stopSession(shareId);
        return ResponseEntity.ok().build();
    }
}
