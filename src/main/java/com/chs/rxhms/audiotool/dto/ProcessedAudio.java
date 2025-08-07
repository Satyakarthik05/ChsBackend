package com.chs.rxhms.audiotool.dto;

public class ProcessedAudio {
    private final byte[] bytes;
    private final String filename;
    private final String contentType;

    public ProcessedAudio(byte[] bytes, String filename, String contentType) {
        this.bytes = bytes;
        this.filename = filename;
        this.contentType = contentType;
    }

    public byte[] getBytes() {
        return bytes;
    }

    public String getFilename() {
        return filename;
    }

    public String getContentType() {
        return contentType;
    }
}
