package com.example.livelocationshare.dto;

public class StartShareResponse {
    private String shareId;
    private String viewerUrl;

    public StartShareResponse(String shareId, String viewerUrl) {
        this.shareId = shareId;
        this.viewerUrl = viewerUrl;
    }

    public String getShareId() { return shareId; }
    public String getViewerUrl() { return viewerUrl; }
}
